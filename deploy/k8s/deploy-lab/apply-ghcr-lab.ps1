# deploy-lab: MySQL + GHCR Spring Boot (port-forward 테스트용)
# 사전: minikube start, ghcr-secret (이미지 pull), app/.env 존재

$ErrorActionPreference = "Stop"
$Root = (Resolve-Path (Join-Path $PSScriptRoot "../../..")).Path
$EnvFile = Join-Path $Root "app\.env"
$Ns = "deploy-lab"

if (-not (Test-Path $EnvFile)) {
    Write-Error "app\.env 가 없습니다. app\.env.example 을 복사해 MYSQL_PASSWORD, JWT_SECRET 을 설정하세요."
}

kubectl create namespace $Ns --dry-run=client -o yaml | kubectl apply -f -

kubectl create secret generic app-env `
    --namespace=$Ns `
    --from-env-file=$EnvFile `
    --dry-run=client -o yaml | kubectl apply -f -

kubectl apply -f (Join-Path $PSScriptRoot "mysql.yaml")
kubectl apply -f (Join-Path $PSScriptRoot "ghcr-app.yaml")

Write-Host ""
Write-Host "배포 후 확인:" -ForegroundColor Cyan
Write-Host "  kubectl get pods -n $Ns -w"
Write-Host "  kubectl logs -n $Ns -l app=ghcr-test -f"
Write-Host ""
Write-Host "포트 포워드 (Pod READY 1/1 이후):" -ForegroundColor Cyan
Write-Host "  kubectl port-forward -n $Ns svc/ghcr-test 18080:8080"
Write-Host "  http://127.0.0.1:18080/api/version"