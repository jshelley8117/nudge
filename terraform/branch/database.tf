locals {
  # Postgres identifiers are safest with underscores rather than hyphens.
  db_name = replace(local.resource_prefix, "-", "_")
}

resource "google_sql_database" "branch" {
  name     = local.db_name
  instance = local.sql_instance_name

  depends_on = [google_sql_user.branch]
}

# Special characters are disabled so the password can be dropped into a JDBC URL without escaping.
resource "random_password" "db" {
  length  = 32
  special = false
}

resource "google_sql_user" "branch" {
  name     = local.db_name
  instance = local.sql_instance_name
  password = random_password.db.result
}

# Each key becomes an environment variable in the app container (see env_from in app.tf).
resource "kubernetes_secret_v1" "db" {
  metadata {
    name      = "${local.resource_prefix}-db"
    namespace = kubernetes_namespace_v1.branch.metadata[0].name
    labels    = local.common_labels
  }

  data = {
    SPRING_DATASOURCE_URL      = "jdbc:postgresql://${local.sql_private_ip_address}:5432/${local.db_name}"
    SPRING_DATASOURCE_USERNAME = google_sql_user.branch.name
    SPRING_DATASOURCE_PASSWORD = random_password.db.result
  }
}

# Admin credentials for the grant Job only. psql reads PGUSER and PGPASSWORD from the environment.
resource "kubernetes_secret_v1" "db_admin" {
  metadata {
    name      = "${local.resource_prefix}-db-admin"
    namespace = kubernetes_namespace_v1.branch.metadata[0].name
    labels    = local.common_labels
  }

  data = {
    PGUSER     = local.sql_admin_user
    PGPASSWORD = local.sql_admin_password
  }
}

# Postgres 15+ blocks table creation in the public schema for normal users, so the branch user
# would fail on its first CREATE TABLE. This one-time Job runs as the admin and grants access.
# The SQL is idempotent, so re-running it is safe.
resource "kubernetes_job_v1" "db_grants" {
  metadata {
    name      = "${local.resource_prefix}-db-grants"
    namespace = kubernetes_namespace_v1.branch.metadata[0].name
    labels    = local.common_labels
  }

  spec {
    backoff_limit = 3

    template {
      metadata {
        labels = local.common_labels
      }

      spec {
        restart_policy = "Never"

        container {
          name    = "psql"
          image   = "postgres:16-alpine"
          command = ["sh", "-c", "psql -h \"$DB_HOST\" -d ${local.db_name} -v ON_ERROR_STOP=1 -c 'GRANT ALL ON SCHEMA public TO ${google_sql_user.branch.name};'"]

          env {
            name  = "DB_HOST"
            value = local.sql_private_ip_address
          }

          env_from {
            secret_ref {
              name = kubernetes_secret_v1.db_admin.metadata[0].name
            }
          }
        }
      }
    }
  }

  # Wait for the Job to finish so the app never starts before its tables can be created.
  wait_for_completion = true

  timeouts {
    create = "5m"
  }

  depends_on = [google_sql_database.branch, google_sql_user.branch]
}
