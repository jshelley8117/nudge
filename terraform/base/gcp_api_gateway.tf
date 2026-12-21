locals {
  api_id               = "${var.project_name}-${var.environment}-api"
  api_config_id_prefix = "${var.project_name}-${var.environment}-api-config-"
  api_gateway_id       = "${var.project_name}-${var.region}-${var.environment}-gateway"

  # The API Gateway is created only after the shared Gateway's IP is provisioned
  create_api_gateway = var.shared_gateway_ip != "" ? 1 : 0
}

resource "google_api_gateway_api" "nudge_gke_api" {
  provider = google-beta
  api_id   = local.api_id
}

resource "google_api_gateway_api_config" "nudge_gke_api_config" {
  count                = local.create_api_gateway
  provider             = google-beta
  api                  = google_api_gateway_api.nudge_gke_api.api_id
  api_config_id_prefix = local.api_config_id_prefix

  openapi_documents {
    document {
      path = "openapi.yaml"
      contents = base64encode(templatefile("${path.module}/../configs/openapi.yaml", {
        backend_address = "https://${var.shared_gateway_ip}/"
      }))
    }
  }


  lifecycle {
    create_before_destroy = true
  }

}

resource "google_api_gateway_gateway" "nudge_gke_gateway" {
  count      = local.create_api_gateway
  provider   = google-beta
  api_config = google_api_gateway_api_config.nudge_gke_api_config[0].id
  gateway_id = local.api_gateway_id
}
