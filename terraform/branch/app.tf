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
        termination_grace_period_seconds = 30
        container {
          name  = "app"
          image = var.app_image

          port {
            name           = "http"
            container_port = 8080
          }

          port {
            name           = "management"
            container_port = 8081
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

          # Gives the JVM + Spring + JPA time to boot before liveness/readiness kicks in
          startup_probe {
            http_get {
              path = "/actuator/health/liveness"
              port = "management"
            }
            failure_threshold = 45 # 45 x 3s = 135s seconds before failing
            period_seconds    = 3
          }

          # Restarts the container only if the app itself is broken/unresponsive
          liveness_probe {
            http_get {
              path = "/actuator/health/liveness"
              port = "management"
            }
            period_seconds    = 10
            timeout_seconds   = 3
            failure_threshold = 3
          }

          # Control whether the Service routes traffic to this pod
          readiness_probe {
            http_get {
              path = "/actuator/health/readiness"
              port = "management"
            }
            period_seconds    = 10
            timeout_seconds   = 3
            failure_threshold = 3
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