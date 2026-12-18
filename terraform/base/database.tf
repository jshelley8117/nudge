data "google_compute_network" "default" {
  name = "default"
}

# A block of private IPs inside the VPC that Google's managed services (Cloud SQL) can use.
resource "google_compute_global_address" "sql_private_range" {
  name          = "${var.project_name}-${var.environment}-sql-range"
  purpose       = "VPC_PEERING"
  address_type  = "INTERNAL"
  prefix_length = 16
  network       = data.google_compute_network.default.id
}

# Peers our VPC with Google's service network so the reserved range is routable.
resource "google_service_networking_connection" "sql" {
  network                 = data.google_compute_network.default.id
  service                 = "servicenetworking.googleapis.com"
  reserved_peering_ranges = [google_compute_global_address.sql_private_range.name]
}

# One shared Postgres instance. Each branch gets its own database and user on it (see terraform/branch/database.tf).
resource "google_sql_database_instance" "shared" {
  name                = "${var.project_name}-${var.environment}-postgres"
  region              = var.region
  database_version    = "POSTGRES_16"
  deletion_protection = false

  settings {
    edition = "ENTERPRISE"
    tier    = "db-f1-micro"

    backup_configuration {
      enabled = false
    }

    ip_configuration {
      ipv4_enabled    = false
      private_network = data.google_compute_network.default.id
    }
  }

  depends_on = [google_service_networking_connection.sql]
}

# Admin user used only by the one-time grant Job in each branch namespace (see terraform/branch/database.tf).
# Cloud SQL gives users created this way the cloudsqlsuperuser role, which can grant schema privileges.
resource "random_password" "sql_admin" {
  length  = 32
  special = false
}

resource "google_sql_user" "admin" {
  name     = "nudge_admin"
  instance = google_sql_database_instance.shared.name
  password = random_password.sql_admin.result
}
