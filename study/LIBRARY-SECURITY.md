# spring-boot-starter-security 정리

## 1) 이 라이브러리가 하는 일

`implementation 'org.springframework.boot:spring-boot-starter-security'`를 추가하면,
Spring Security 관련 핵심 의존성을 한 번에 가져오고 보안 기본 설정이 자동 적용됩니다.

즉, 인증(Authentication)과 인가(Authorization)를 바로 시작할 수 있게 해주는 스타터입니다.

## 2) 함께 들어오는 핵심 구성

- `spring-security-config`: 보안 설정 DSL (`HttpSecurity` 등)
- `spring-security-web`: 필터 체인 기반 웹 보안
- `spring-security-core`: 사용자/권한/인증 핵심 모델
- (웹 프로젝트 기준) 기본 로그인/로그아웃, 비밀번호 인코더 등

## 3) 추가 직후 기본 동작

보통 의존성만 추가해도 애플리케이션이 "보호 모드"가 됩니다.

- 모든 요청이 기본적으로 인증 필요
- 기본 로그인 페이지 제공
- 기본 사용자(`user`) 생성(개발 단계)
- 콘솔에 임시 비밀번호 출력
- CSRF 보호 기본 활성화

그래서 기존에 열려 있던 API가 갑자기 `401/403`이 나는 것이 정상입니다.

## 4) 실무에서 가장 많이 하는 설정

Spring Boot 3.x에서는 `WebSecurityConfigurerAdapter` 대신
`SecurityFilterChain` 빈 등록 방식이 표준입니다.

```java
@Bean
SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable())
        .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/api/public/**").permitAll()
            .anyRequest().authenticated()
        );

    return http.build();
}
```

## 5) JWT 기반 프로젝트에서의 의미

현재 프로젝트처럼 `java-jwt`를 함께 쓰면 보통 아래 흐름으로 확장합니다.

- 로그인 성공 시 JWT 발급
- 요청 헤더의 JWT 검증 필터 추가
- 검증 성공 시 `SecurityContext`에 인증 정보 저장
- URL/역할 기반 인가(`hasRole`, `hasAuthority`) 적용

즉, `starter-security`는 "보안 엔진", JWT는 "인증 토큰 방식"입니다.

## 6) 장점 / 주의점

장점

- 검증된 보안 필터 체인 사용
- 표준화된 인증/인가 구조
- 메서드 보안(`@PreAuthorize`) 등 확장 쉬움

주의점

- 기본값이 강해서 처음엔 접근 차단이 많이 발생
- CORS, CSRF, 세션 정책을 서비스 방식(API 서버/웹 서버)에 맞게 조정 필요
- 운영 환경에서는 기본 사용자/기본 비밀번호 방식 사용 금지

## 7) 한 줄 정리

`spring-boot-starter-security`는 스프링 부트 앱에 인증/인가 보안을 빠르게 붙이는 기본 스타터이며,
실무에서는 `SecurityFilterChain` + (필요 시) JWT 필터 조합으로 커스터마이징해 사용합니다.
