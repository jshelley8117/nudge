resource "google_artifact_registry_repository" "nudge_images" {
  location      = var.region
  repository_id = "${var.project_name}-${var.environment}"
  description   = "Container images for ${var.project_name} (${var.environment})"
  format        = "DOCKER"

  # Keeps 5 most recent versions of images
  cleanup_policies {
    id     = "retain-latest-5"
    action = "KEEP"
    most_recent_versions {
      keep_count = 5
    }
  }

  # Deletes old images that are not among the most recent 5 versions
  cleanup_policies {
    id     = "delete-old-images"
    action = "DELETE"
    condition {
      tag_state = "ANY"
    }
  }
}