variable "environment" {
  description = "The environment for the deployment (e.g., non-prod, prod)"
  type        = string
  default     = "prod"
}

variable "region" {
  description = "The GCP region to deploy resources in"
  type        = string
  default     = "us-central1"
}

variable "project_id" {
  description = "The GCP project ID where resources will be created"
  type        = string
}

variable "project_name" {
  description = "The name of the GCP project"
  type        = string
  default     = "nudge"
}

variable "shared_gateway_ip" {
  description = "External IP of the shared Gateway. Leave empty until the Gateway is provisioned"
  type        = string
  default     = ""
}

variable "ci_service_account" {
  description = "Email of the Github Actions service account allowed to push images to Artifact Registry"
  type        = string
}