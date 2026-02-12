# Spring Profile 설정 정리 (dev / prod)

이 프로젝트는 실행 환경에 따라 설정 파일을 분리해서 사용합니다.

- 공통 진입 파일: `src/main/resources/application.properties`
- 개발 환경: `src/main/resources/application-dev.properties`
- 운영 환경: `src/main/resources/application-prod.properties`

## 1) 프로파일 선택 방식

`application.properties`에서 어떤 프로파일을 기본으로 쓸지 정합니다.

```properties
spring.profiles.active=dev
```

즉, 현재는 기본 실행 시 `dev` 설정이 적용됩니다.

## 2) dev 설정 (`application-dev.properties`)

개발용 설정입니다.

- DB: H2 메모리 DB 사용
- JPA DDL: `create` (앱 실행 시 테이블 생성)
- SQL 로그: 출력 (`show-sql=true`, `format_sql=true`)
- 로그 레벨: `DEBUG`
- CORS: 전체 허용 (`*`)
- H2 콘솔: 사용

핵심 목적:

- 빠르게 개발/테스트 가능
- 로컬에서 즉시 실행 가능

## 3) prod 설정 (`application-prod.properties`)

실서비스(운영)용 설정입니다.

- DB: MySQL 사용
- DB 접속 정보: 환경변수 사용
  - `RDS_HOSTNAME`, `RDS_PORT`, `RDS_DB_NAME`
  - `RDS_USERNAME`, `RDS_PASSWORD`
- JPA DDL: `none` (운영에서 자동 테이블 변경 방지)
- 로그 레벨: `INFO`
- CORS: 특정 프론트 주소만 허용
  - `http://${FRONTEND_HOSTNAME}:${FRONTEND_PORT}`
- H2 콘솔: 비활성화

핵심 목적:

- 보안/안정성 확보
- 운영 DB와 외부 설정(환경변수) 기반으로 안전하게 동작

## 4) dev vs prod 한눈에 보기

| 항목 | dev | prod |
|---|---|---|
| DB | H2 (in-memory) | MySQL |
| DDL 자동화 | `create` | `none` |
| SQL 로그 | 많음 | 최소 |
| 로깅 레벨 | `DEBUG` | `INFO` |
| CORS | `*` | 지정 도메인 |
| H2 콘솔 | `true` | `false` |

## 5) 실행 시 프로파일 바꾸기

기본은 `dev`이지만, 실행 시 `prod`로 변경해서 실행할 수 있습니다.

예시:

```bash
java -jar app.jar --spring.profiles.active=prod
```

## 6) 정리

- `dev`: 개발 편의성 중심
- `prod`: 보안/안정성 중심
- 공통 파일(`application.properties`)에서 기본 프로파일을 지정하고,
  환경별 파일(`application-dev.properties`, `application-prod.properties`)에서 상세 설정을 분리합니다.
