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
  sql_instance_name        = data.terraform_remote_state.base.outputs.sql_instance_name
  sql_private_ip_address   = data.terraform_remote_state.base.outputs.sql_private_ip_address
  sql_admin_user           = data.terraform_remote_state.base.outputs.sql_admin_user
  sql_admin_password       = data.terraform_remote_state.base.outputs.sql_admin_password
}