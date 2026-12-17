data "terraform_remote_state" "base" {
  backend = "gcs"
  config = {
    bucket = "nudge-terraform-state"
    prefix = var.base_state_prefix
  }
}

locals {
  shared_gateway_name      = data.terraform_remote_state.base.outputs.shared_gateway_name
  shared_gateway_namespace = data.terraform_remote_state.base.outputs.shared_gateway_namespace
}