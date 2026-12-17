resource "kubernetes_namespace_v1" "gateway_system" {
  metadata {
    name   = "gateway-system"
    labels = { managed_by = "terraform" }
  }
}

resource "kubernetes_manifest" "shared_gateway" {
  manifest = {
    apiVersion = "gateway.networking.k8s.io/v1"
    kind       = "Gateway"
    metadata = {
      name      = "${var.project_name}-${var.environment}-k8s-gateway"
      namespace = kubernetes_namespace_v1.gateway_system.metadata[0].name
      labels    = { managed_by = "terraform" }
    }
    spec = {
      gatewayClassName = "gke-l7-global-external-managed"
      listeners = [{
        name     = "http"
        protocol = "HTTP"
        port     = 80
        allowedRoutes = {
          namespaces = {
            from     = "Selector"
            selector = { matchLabels = { "nudge.io/branch-route" = "true" } }
          }
        }
      }]
    }
  }
}