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