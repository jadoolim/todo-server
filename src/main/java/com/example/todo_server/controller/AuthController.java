package com.example.todo_server.controller;

import com.example.todo_server.entity.User;
import com.example.todo_server.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // 다른 도메인(프론트엔드 등)에서도 접근 가능하게 설정
public class AuthController {

    private final AuthService authService;

    // 회원가입 API (POST /auth/signup)
    @PostMapping("/signup")
    public User signup(@RequestBody User user) {
        // AuthService의 회원가입 로직을 실행
        return authService.signup(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        // 사용자가 보낸 username과 password로 로그인 시도
        return authService.login(user.getUsername(), user.getPassword());
    }
}