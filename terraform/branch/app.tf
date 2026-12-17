resource "kubernetes_deployment_v1" "app" {
  metadata {
    name      = "${local.resource_prefix}-app"
    namespace = kubernetes_namespace_v1.branch.metadata[0].name
    labels    = local.common_labels
  }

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