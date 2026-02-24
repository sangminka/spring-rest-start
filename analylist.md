# 프로젝트 분석 보고서 (Project Analysis Report)

## 1. 프로젝트 개요
- **기술 스택**: Spring Boot 3.5.5, Java 21, Spring Data JPA, Spring Security, JWT, H2 (In-memory)
- **목적**: RESTful API 기반의 보안이 강화된 게시판 서비스 프로토타입
- **핵심 아키텍처**:
    - **Security**: JWT(JSON Web Token)를 이용한 Stateless 인증 체계
    - **Optimization**: Hibernate 배치 로딩(`batch_fetch_size`)을 통한 N+1 문제 해결
    - **Common Logic**: AOP를 이용한 유효성 검사 및 `@RestControllerAdvice`를 이용한 공통 예외 처리

## 2. 패키지 및 파일 구조
- `com.metacoding.springv2`
    - `_core`: 시스템 전반에 걸친 공통 기능 (Filter, Handler, Util, Config)
    - `user`: 회원 도메인 (회원가입, 로그인, 정보수정)
    - `board`: 게시글 도메인 (목록, 상세, 쓰기, 수정, 삭제)
    - `reply`: 댓글 도메인 (쓰기, 삭제)
    - `admin`: 관리자 도메인 (권한 제한 구역)

## 3. 핵심 도메인 모델 (Entities)
1.  **User (user_tb)**: 
    - `UserDetails`를 상속받아 시큐리티와 통합
    - `roles` 필드를 통해 다중 권한(USER, ADMIN) 관리
2.  **Board (board_tb)**: 
    - `User`와 다대일(N:1) 관계
    - `Reply`와 일대다(1:N) 관계 (Cascade Delete 적용)
3.  **Reply (reply_tb)**: 
    - `User`, `Board`와 각각 다대일(N:1) 관계

## 4. 보안 체계 (Security & JWT)
- **Stateless 인증**: 세션을 사용하지 않고 JWT 토큰을 Header(`Authorization: Bearer <JWT>`)로 전달
- **JwtUtil/Provider**: 토큰 생성(HMAC512 알고리즘) 및 검증, 인증 객체 생성 담당
- **JwtAuthorizationFilter**: 모든 API 요청(`/api/**`)에 대해 토큰의 유효성을 검사하고 시큐리티 컨텍스트에 인증 정보 등록
- **CORS 설정**: 모든 도메인(`*`)에 대해 허용하여 프론트엔드 협업 환경 구축

## 5. 주요 엔지니어링 패턴
- **GlobalValidationHandler (AOP)**: 
    - `@Valid`와 `Errors`가 선언된 컨트롤러 메서드 실행 전 자동으로 에러를 가로채 `Exception400` 발생
- **GlobalExceptionHandler**: 
    - 비즈니스 로직에서 발생하는 커스텀 예외(400, 401, 403, 404, 500)를 가로채 일관된 JSON 형식(`Resp`)으로 응답
- **DTO(Data Transfer Object) 패턴**: 
    - 엔티티 노출을 최소화하기 위해 각 기능별로 내부 클래스 형태의 Request/Response DTO 사용
- **Fetch Join & Batch Size**: 
    - `BoardRepository`에서 `join fetch`를 사용하여 유저 정보를 가져오고, 댓글 목록은 `batch_fetch_size: 100`을 통해 성능 최적화

## 6. API 엔드포인트 요약
- **Public**: `/join` (가입), `/login` (로그인), `/check-username` (중복체크)
- **Protected (`/api/**`)**: 
    - 게시글 CRUD, 댓글 CRUD, 회원 정보 조회 및 수정
- **Admin (`/admin/**`)**: 
    - `ADMIN` 권한 소유자만 접근 가능

---
*작성일: 2026-02-23*
*작성자: Gemini CLI*
