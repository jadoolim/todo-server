package com.example.todo_server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.todo_server.entity.Member;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    // 기본적으로 저장, 조회, 삭제 기능이 내장되어 있습니다!
    List<Member> findByTodoDate(LocalDate todoDate);
}