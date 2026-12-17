locals {
  resource_prefix = "${var.project_name}-${var.environment}-${var.branch_slug}"
  common_labels = {
    environment = var.environment
    branch      = var.branch_slug
    managed_by  = "terraform"
  }
}

resource "kubernetes_namespace_v1" "branch" {
  metadata {
    name   = local.resource_prefix
    labels = merge(local.common_labels, { "nudge.io/branch-route" = "true" })
  }
}