package com.example.todo_server.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "members") // 아까 만든 테이블 이름
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT 설정
    private Long id;
    private String name; // 할 일 내용
    private boolean completed = false; // 완료 여부를 저장할 필드 추가 (기본값은 false)
    private LocalDate todoDate = LocalDate.now();

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}