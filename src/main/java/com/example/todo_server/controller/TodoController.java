package com.example.todo_server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo_server.entity.Member;
import com.example.todo_server.repository.MemberRepository;

import java.time.LocalDate;
import java.util.List;

@RestController // JSON 형태로 데이터를 웹에 쏴줍니다.
@CrossOrigin(origins = "*")
public class TodoController {

    @Autowired
    private MemberRepository memberRepository;

    // 목록 가져오기
    @GetMapping("/todos") // 브라우저 주소창에 /todos를 붙이면 실행됩니다.
    public List<Member> getTodos(@RequestParam(required = false) String date) {
        if (date != null) {
            LocalDate localDate = LocalDate.parse(date); // 문자열을 날짜 객체로 변환
            return memberRepository.findByTodoDate(localDate); // 그 날짜 데이터만 변환
        }
        return memberRepository.findAll();
    }

    // 데이터 저장
    @PostMapping("/todos") // 데이터를 보낼 때는 PostMapping을 씁니다.
    public Member saveTodo(@RequestBody Member member) {
        return memberRepository.save(member); // 전달받은 할 일을 DB에 저장!
    }

    // 삭제
    @DeleteMapping("/todos/{id}") // /todos/1 같은 형식으로 요청을 받습니다.
    public void deleteTodo(@PathVariable Long id) {
        memberRepository.deleteById(id); // DB에서 해당 ID 삭제!
    }

    // 수정
    @PutMapping("/todos/{id}")
    public Member updateTodo(@PathVariable Long id, @RequestBody Member memberDetails) {
        // DB에서 해당 ID의 데이터 찾기
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("데이터 없음"));

        // 새 내용으로 업데이트
        member.setName(memberDetails.getName());
        member.setCompleted(memberDetails.isCompleted());
        member.setTodoDate(memberDetails.getTodoDate());

        // 다시 DB에 저장
        return memberRepository.save(member);
    }
}