variable "dotenv_path" {
  description = "Spring app .env (MYSQL_PASSWORD, JWT_SECRET 등). 모듈 기준 상대 경로."
  type        = string
  default     = "../../../app/.env"
}