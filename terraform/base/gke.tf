locals {
  cluster_name = "${var.project_name}-${var.region}-${var.environment}-cluster"
}

resource "google_container_cluster" "primary" {
  name     = local.cluster_name
  location = var.region

  # Enables Autopilot mode for the cluster, which automatically manages the cluster's infrastructure and scaling.
  enable_autopilot = true

  # This is false so that the cluster can be deleted via terraform without manual console intervention
  deletion_protection = false

  gateway_api_config {
    channel = "CHANNEL_STANDARD"
  }
}
