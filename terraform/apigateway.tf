locals {
    id = "${var.project_name}-${var.region}-${var.environment}-api"
}

resource "google_api_gateway_api" "primary" {
    provider = google-beta
    api_id = local.id
}