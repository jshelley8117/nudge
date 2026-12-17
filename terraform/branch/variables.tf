variable "environment" {
  description = "The environment for the deployment (e.g., nonprod, prod)"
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

variable "branch_slug" {
  description = "Sanitized, DNS-safe branch identifier (lowercase alphanumeric and hyphens, max 32 chars)"
  type        = string

  validation {
    condition     = can(regex("^[a-z0-9]([a-z0-9-]{0,30}[a-z0-9])?$", var.branch_slug))
    error_message = "branch_slug must be 1-32 characters, lowercase alphanumeric and hyphens only, starting and ending with an alphanumeric character."
  }
}

variable "base_state_prefix" {
  description = "GCS state prefix of the base layer for this environment (e.g. nudge/terraform/state/non_prod)"
  type        = string
}

variable "app_image" {
  description = "Full container image address for the app, including tag"
  type        = string
}