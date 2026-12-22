resource "kubernetes_manifest" "branch_route" {
  manifest = {
    apiVersion = "gateway.networking.k8s.io/v1"
    kind       = "HTTPRoute"
    metadata = {
      name      = "${local.resource_prefix}-route"
      namespace = kubernetes_namespace_v1.branch.metadata[0].name
      labels    = local.common_labels
    }
    spec = {
      parentRefs = [{
        name      = local.shared_gateway_name
        namespace = local.shared_gateway_namespace
      }]
      rules = [{
        matches = [{ path = { type = "PathPrefix", value = "/${var.branch_slug}" } }]
        filters = [{
          type       = "URLRewrite"
          urlRewrite = { path = { type = "ReplacePrefixMatch", replacePrefixMatch = "/" } }
        }]
        backendRefs = [{ name = "${local.resource_prefix}-svc", port = 8080 }]
      }]
    }
  }
}

resource "kubernetes_manifest" "app_health_check_policy" {
  manifest = {
    apiVersion = "networking.gke.io/v1"
    kind       = "HealthCheckPolicy"
    metadata = {
      name      = "${local.resource_prefix}-health-check"
      namespace = kubernetes_namespace_v1.branch.metadata[0].name
      labels    = local.common_labels
    }
    spec = {
      default = {
        checkIntervalSec   = 10
        timeoutSec         = 3
        healthyThreshold   = 1
        unhealthyThreshold = 3
        config = {
          type = "HTTP"
          httpHealthCheck = {
            portSpecification = "USE_FIXED_PORT"
            port              = 8081
            requestPath       = "/actuator/health/readiness"
          }
        }
      }
      targetRef = {
        group = ""
        kind  = "Service"
        name  = kubernetes_service_v1.app.metadata[0].name
      }
    }
  }
}