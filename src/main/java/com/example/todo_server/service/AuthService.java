package com.example.todo_server.service;

import com.example.todo_server.entity.User;
import com.example.todo_server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User signup(User user) {
        // 1. 비밀번호 암호화 (SecurityConfig에서 만든 도구 사용)
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        
        // 2. DB에 저장
        return userRepository.save(user);
    }

    public User login(String username, String password) {
        // 1. DB에서 해당 username을 가진 사용자 찾기
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
        
        // 2. 입력된 비밀번호와 DB의 암호화된 비밀번호 비교
        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        } else {
            throw new RuntimeException("비밀번호가 일치하지 않습니다.");
        }
    }
}