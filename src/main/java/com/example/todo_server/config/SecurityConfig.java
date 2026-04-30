package com.example.todo_server.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // POST 요청 테스트를 위해 CSRF 보안 비활성화
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**").permitAll() // /auth로 시작하는 모든 경로는 로그인 없이 통과!
                .anyRequest().authenticated() // 그 외의 모든 요청은 로그인이 필요함
            );
        
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt 알고리즘으로 비밀번호를 암호화하겠다고 선언!
        return new BCryptPasswordEncoder();
    }
}