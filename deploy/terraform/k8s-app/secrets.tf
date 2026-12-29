locals {
  dotenv_content = trimspace(file("${path.module}/${var.dotenv_path}"))
  dotenv_lines = [
    for raw in split("\n", local.dotenv_content) : trimspace(raw)
    if trimspace(raw) != "" && !startswith(trimspace(raw), "#")
  ]
  # KEY=VALUE (VALUE에 = 포함 가능)
  dotenv_map = {
    for line in local.dotenv_lines :
    trimspace(split("=", line)[0]) => trimspace(
      join("=", slice(split("=", line), 1, length(split("=", line))))
    )
  }
}

resource "kubernetes_secret" "app_env" {
  metadata {
    name      = "app-env"
    namespace = kubernetes_namespace.tf_lab.metadata[0].name
  }

  data = local.dotenv_map
}