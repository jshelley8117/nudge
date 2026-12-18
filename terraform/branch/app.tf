resource "kubernetes_deployment_v1" "app" {
  metadata {
    name      = "${local.resource_prefix}-app"
    namespace = kubernetes_namespace_v1.branch.metadata[0].name
    labels    = local.common_labels
  }

  # Wait for the schema grants before starting the app.
  depends_on = [kubernetes_job_v1.db_grants]

  spec {
    replicas = 1

    selector {
      match_labels = { app = "${local.resource_prefix}-app" }
    }

    template {
      metadata {
        labels = { app = "${local.resource_prefix}-app" }
      }

      spec {
        container {
          name  = "app"
          image = var.app_image

          port {
            container_port = 8080
          }

          # Autopilot bills for what pods request. Without this it assumes about 0.5 vCPU and 2Gi memory.
          resources {
            requests = {
              cpu    = "250m"
              memory = "512Mi"
            }
          }

          env_from {
            secret_ref {
              name = kubernetes_secret_v1.db.metadata[0].name
            }
          }

          # Small pool: the shared instance has a limited max_connections, shared by every branch.
          env {
            name  = "SPRING_DATASOURCE_HIKARI_MAXIMUM_POOL_SIZE"
            value = "3"
          }
        }
      }
    }
  }
}

resource "kubernetes_service_v1" "app" {
  metadata {
    name      = "${local.resource_prefix}-svc"
    namespace = kubernetes_namespace_v1.branch.metadata[0].name
    labels    = local.common_labels
  }

  spec {
    selector = { app = "${local.resource_prefix}-app" }

    port {
      port        = 8080
      target_port = 8080
    }
  }
}