output "cluster_name" {
  description = "The name of the GKE cluster"
  value       = google_container_cluster.primary.name
}

output "cluster_location" {
  description = "The location of the GKE cluster"
  value       = google_container_cluster.primary.location
}

output "shared_gateway_name" {
  description = "Name of the shared Gateway API gateway in gateway-system"
  value       = kubernetes_manifest.shared_gateway.manifest.metadata.name
}

output "shared_gateway_namespace" {
  description = "Namespace of the shared Gateway"
  value       = kubernetes_manifest.shared_gateway.manifest.metadata.namespace
}

output "shared_gateway_address" {
  description = "External address of the shared load balancer, once provisioned"
  value       = try(kubernetes_manifest.shared_gateway.object.status.addresses[0].value, null)
}

output "image_repository_url" {
  description = "Base address for pushing images, without the image name or tag"
  value       = "${var.region}-docker.pkg.dev/${var.project_id}/${google_artifact_registry_repository.nudge_images.repository_id}"
}