package com.metacoding.springv2._core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.metacoding.springv2._core.filter.JwtAuthorizationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder encode() {
        return new BCryptPasswordEncoder();
    }

    // 시큐리티 필터 등록
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // filter 등록

        // 인증/권한 주소 커스터 마이징
        http.authorizeHttpRequests(authorize -> authorize
                // 어떤주소에 무슨 설정을 할래
                .requestMatchers("/api/**").authenticated() // api로 들어오는 모든 주소 인증 필요
                .anyRequest().permitAll());

        // UsernamePasswordAuthenticationFilter
        // 폼 로그인 비활성화 (POST : x-www-form-urlencoded: username,password)
        http.formLogin(f -> f.disable());

        // 시큐리티가 만든 폼 로그인 인증을 비활성화 하면 sequrity가 나 어떻게 이제 인증해? 하고 베이직 인증 활성화 시킴
        // request 할 때마다 username, password를 요구
        http.httpBasic(b -> b.disable());

        // inpyt 에 csrf 토큰 받는 것을 체크하기
        // ssr 일경우 csrf를 통해 다른 방법으로 넣는 post 요청을 검증 할 수 있음 따라서 csr은 csrf 검증을 할 필요가 없음 =
        // 매우 위험한 생각 나중에 공부
        http.csrf(c -> c.disable());

        // 인증 필터를 변경 우리가 지운 UsernamePasswordAuthenticationFilter 앞에 post/login이 오면
        // login을 시키는 fillter를 생성성
        http.addFilterBefore(new JwtAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}