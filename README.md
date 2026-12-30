# CICD-Lab-KimKiBeom

멋쟁이사자처럼 클라우드 9기 **김기범** 교육생의 DevOps 무중단 배포 및 쿠버네티스 실습 저장소입니다.

## 디렉터리 구조

```text
CICD-Lab-KimKiBeom/
├── app/       # Spring Boot 애플리케이션(Gradle, Dockerfile)
├── deploy/    # Nginx 설정, 배포 자동화 스크립트, Kubernetes / Argo Rollouts YAML
├── .gitignore
└── README.md
```

## 시작 가이드

1. 이 저장소를 로컬로 `git clone` 합니다.
2. Spring Boot 소스는 `app/` 루트(Gradle·`src/`·`Dockerfile`)에 두고, 로컬 시크릿은 `app/.env`(`app/.env.example` 참고)로 관리합니다.
3. MySQL은 `app/`에서 `docker compose up -d`로 컨테이너를 띄운 뒤 `./gradlew bootRun` 합니다.
4. Nginx 설정, 배포 스크립트, Kubernetes 매니페스트는 `deploy/` 폴더에서 관리합니다.
5. 저장소의 Issues 탭에 등록된 1주차 일일 실습 체크리스트를 진행하며 완료 항목을 체크하고 이슈를 마감합니다.