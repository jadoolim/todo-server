package com.example.todo_server.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users") // DB에 'users'라는 이름의 테이블로 만들어집니다.
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username; // 로그인할 때 쓸 아이디

    @Column(nullable = false)
    private String password; // 암호화된 비밀번호가 저장될 곳
}