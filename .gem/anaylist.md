# Spring REST 프로젝트 분석 (현재 코드 기준)

## 1. 프로젝트 개요

`spring-rest-start`는 Spring Boot 3.5 기반의 REST API 서버입니다. 
JWT 인증을 사용하며, 사용자/인증/게시글 도메인을 중심으로 구성되어 있습니다.

## 2. 기술 스택

- Java 21
- Spring Boot 3.5.5
- Spring Web, Spring Data JPA, Spring Security, Validation
- H2(개발), MySQL(운영)
- Lombok
- Auth0 `java-jwt`
- Gradle

## 3. 패키지 구조

- `com.metacoding.springv2._core`
- `config`: `SecurityConfig`
- `filter`: `JwtAuthorizationFilter`
- `handler`: 전역 예외/검증 핸들러
- `util`: `JwtProvider`, `JwtUtil`, `Resp`, `RespFilter`
- `com.metacoding.springv2.auth`
- `AuthController`, `AuthService`, 요청/응답 DTO
- `com.metacoding.springv2.user`
- `UserController`, `UserService`, `UserRepository`, 엔티티/DTO
- `com.metacoding.springv2.board`
- `BoardController`, `BoardService`, `BoardRepository`, 엔티티/DTO
- `com.metacoding.springv2.admin`
- `AdminController` 구현, `AdminService`는 현재 빈 클래스
- `com.metacoding.springv2.reply`
- 엔티티/리포지토리는 존재, `ReplyController`, `ReplyService`는 현재 빈 클래스

## 4. 현재 구현된 API

| Method | URI | 설명 | 인증/권한 |
| --- | --- | --- | --- |
| POST | `/join` | 회원가입 | 불필요 |
| POST | `/login` | 로그인(JWT 발급) | 불필요 |
| GET | `/check-username?username=` | 유저네임 중복체크 | 불필요 |
| GET | `/health` | 헬스체크 | 불필요 |
| GET | `/api/users/{id}` | 회원 정보 조회 | 인증 필요 |
| GET | `/api/boards` | 게시글 목록 조회 | 인증 필요 |
| GET | `/admin/test` | 관리자 테스트 페이지 | ADMIN 권한 |

## 5. 보안/인증 구성

- 세션을 사용하지 않는 Stateless 구조 (`SessionCreationPolicy.STATELESS`)
- `JwtAuthorizationFilter`를 `UsernamePasswordAuthenticationFilter` 앞에 등록
- `/api/**`는 인증 필요
- `/admin/**`는 `ROLE_ADMIN` 필요
- 나머지 요청은 허용
- CORS 전역 허용(`*`)

## 6. 데이터/환경 설정

- `application-dev.properties`
- H2 in-memory, `ddl-auto=create`, `db/data.sql` 초기 데이터 주입
- `application-prod.properties`
- MySQL 연결 정보 환경변수 기반
- `application.properties`
- 기본 활성 프로파일: `dev`

## 7. 현재 상태 요약

- 완료
- 회원가입/로그인/JWT 인증 흐름
- 유저네임 중복체크
- 유저 단건 조회
- 게시글 목록 조회
- 미완료(또는 스켈레톤)
- 게시글 상세 조회 API
- 댓글 기능 API
- 관리자 서비스 로직

## 8. 다음 작업 우선순위 제안

1. 게시글 상세 조회 API(`GET /api/boards/{id}`) 구현
2. Reply Controller/Service 실제 로직 구현
3. 예외 응답 규격(코드/메시지) 문서화 및 테스트 보강
