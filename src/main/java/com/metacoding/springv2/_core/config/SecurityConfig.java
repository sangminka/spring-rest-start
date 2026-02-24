package com.metacoding.springv2._core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.metacoding.springv2._core.filter.JwtAuthorizationFilter;
import com.metacoding.springv2._core.util.RespFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder encode() {
        return new BCryptPasswordEncoder();
    }

    // 시큐리티 필터 등록
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.headers(headers -> headers
                .frameOptions(frameOptions -> frameOptions.sameOrigin()));

        // 2. CORS 모든 설정 허용
        http.cors(cors -> cors.configurationSource(corsConfigurationSource()));

        http.exceptionHandling(ex -> ex
                .authenticationEntryPoint(
                        (request, response, authException) -> RespFilter.fail(response, 401, "로그인 후 이용해주세요"))
                .accessDeniedHandler(
                        (request, response, accessDeniedException) -> RespFilter.fail(response, 403, "권한이 없습니다")));

        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        // filter 등록

        // 인증/권한 주소 커스터 마이징
        http.authorizeHttpRequests(authorize -> authorize
                // 어떤주소에 무슨 설정을 할래
                .requestMatchers("/api/**").authenticated() // api로 들어오는 모든 주소 인증 필요
                .requestMatchers("/admin/**").hasAnyRole("ADMIN") // 권한이 어드민인 사람만 이동 할 수 있다.
                .anyRequest().permitAll());

        // 폼 로그인 비활성화 (POST : x-www-form-urlencoded: username,password)
        http.formLogin(f -> f.disable());

        // 시큐리티가 만든 폼 로그인 인증을 비활성화 하면 sequrity가 나 어떻게 이제 인증해? 하고 베이직 인증 활성화 시킴
        // request 할 때마다 username, password를 요구
        http.httpBasic(b -> b.disable());

        http.csrf(c -> c.disable());

        // 인증 필터를 변경 우리가 지운 UsernamePasswordAuthenticationFilter 앞에 post/login이 오면
        // login을 시키는 fillter를 생성성
        http.addFilterBefore(new JwtAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    // 1. CORS 설정
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.addAllowedHeader("*");
        configuration.addAllowedMethod("*");
        configuration.addAllowedOriginPattern("*");
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}