# Using Terraform with `.tfvars` Files

This guide explains how to run Terraform in this project using environment-specific variable files (`.tfvars`) located in [`envs/`](../envs/).

## Directory Structure

```text
terraform/
├── providers.tf          # Terraform (>= 1.10.0) and Google provider (>= 5.0.0) config
├── main.tf               # Google provider configuration using variables
├── variables.tf          # Input variable declarations and defaults
├── gke_cluster.tf        # GKE Autopilot cluster resource
├── docs/                 # Terraform documentation
└── envs/
    ├── non_prod.tfvars   # Variable values for the non-prod environment
    └── prod.tfvars       # Variable values for the prod environment
```

## Available Variables

Variables are declared in [`variables.tf`](../variables.tf):

| Variable | Type | Default | Description |
| :--- | :--- | :--- | :--- |
| `project_id` | `string` | *(required)* | The GCP project ID where resources will be created |
| `environment` | `string` | `"prod"` | Deployment environment name (e.g., `nonprod`, `prod`) |
| `region` | `string` | `"us-central1"` | GCP region to deploy resources in |
| `project_name` | `string` | `"nudge"` | Project name prefix used for resource naming (e.g., `${project_name}-${region}-${environment}-cluster`) |

## Prerequisites

1. **Terraform** `>= 1.10.0` installed.
2. **GCP authentication** configured (for example, via `gcloud auth application-default login` or `GOOGLE_APPLICATION_CREDENTIALS`).

## Running Terraform with `.tfvars`

Run all commands from the `terraform/` directory:

```bash
cd terraform
```

### 1. Initialize the working directory

Run `init` once (or whenever providers/modules change):

```bash
terraform init
```

### 2. Preview changes (`plan`)

Pass the target environment file with `-var-file`:

```bash
# Non-prod
terraform plan -var-file="envs/non_prod.tfvars"

# Prod
terraform plan -var-file="envs/prod.tfvars"
```

> **Note:** Before using [`envs/prod.tfvars`](../envs/prod.tfvars), replace the `PROD_PROJECT_ID` placeholder with your actual GCP project ID and ensure the key is spelled `project_id` (matching [`variables.tf`](../variables.tf)).

### 3. Apply changes (`apply`)

```bash
terraform apply -var-file="envs/non_prod.tfvars"
```

### 4. Tear down resources (`destroy`)

```bash
terraform destroy -var-file="envs/non_prod.tfvars"
```

## Overriding a Single Variable

You can override any value from a `.tfvars` file on the command line with `-var` (CLI `-var` flags take precedence over `-var-file`):

```bash
terraform plan -var-file="envs/non_prod.tfvars" -var="region=us-east1"
```

## Adding a New Environment or Variable

- **New environment:** Create a new file in [`envs/`](../envs/) (for example, `envs/staging.tfvars`) defining `project_id`, `environment`, and `region`, then pass `-var-file="envs/staging.tfvars"`.
- **New variable:** Declare the `variable` block in [`variables.tf`](../variables.tf) first, then set its value in each relevant `envs/*.tfvars` file.
