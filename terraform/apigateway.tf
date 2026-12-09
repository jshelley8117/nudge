locals {
    id = "${var.project_name}-${var.region}-${var.environment}-api"
}

resource "google_api_gateway_api" "primary" {
    provider = google-beta
    api_id = local.id
}

resource "google_api_gateway_api_config" "primary" {
  provider             = google-beta
  api                  = google_api_gateway_api.primary.api_id
  api_config_id_prefix = "my-config-"

  openapi_documents {
    document {
      path     = "spec.yaml"
      contents = filebase64("configs/openapi.yaml")
    }
  }

  lifecycle {
    create_before_destroy = true
  }
}

resource "google_api_gateway_gateway" "primary" {
  provider = google-beta
  api_config = google_api_gateway_api_config.primary.id
  gateway_id = "my-gateway"
}