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

data "google_project" "current" {}

resource "google_artifact_registry_repository_iam_member" "ci_writer" {
  project    = var.project_id
  location   = google_artifact_registry_repository.nudge_images.location
  repository = google_artifact_registry_repository.nudge_images.name
  role       = "roles/artifactregistry.writer"
  member     = "serviceAccount:${var.ci_service_account}"
}

resource "google_artifact_registry_repository_iam_member" "gke_reader" {
  project    = var.project_id
  location   = google_artifact_registry_repository.nudge_images.location
  repository = google_artifact_registry_repository.nudge_images.name
  role       = "roles/artifactregistry.reader"
  member     = "serviceAccount:${data.google_project.current.number}-compute@developer.gserviceaccount.com"
}