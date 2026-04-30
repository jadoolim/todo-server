package com.example.todo_server.repository;

import com.example.todo_server.entity.User; // 방금 만든 User 엔티티 임포트
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    
    // ⭐ 매우 중요: 로그인할 때 입력한 아이디(username)로 
    // DB에서 사용자 정보를 쏙 뽑아오기 위한 메서드입니다.
    Optional<User> findByUsername(String username);
}