# 📝 Todo-Server (Spring Boot)

Spring Security와 JPA를 활용하여 보안이 강화된 백엔드 시스템을 구축하고 있습니다.
## 🚀 사용 기술 (Tech Stack)
- Java 21
- Spring Boot 4.0
- Spring Data JPA
- Spring Security (BCrypt Password Encoder)
- H2 Database

## 🛠 구현 기능 (Current Features)
### 1. 사용자 인증 (Authentication)
- 회원가입: 사용자 정보를 입력받아 DB에 저장합니다.
- 비밀번호 암호화: `BCryptPasswordEncoder`를 사용하여 보안을 강화했습니다.
- 로그인: 암호화된 비밀번호 비교를 통해 사용자 인증을 수행합니다.

## 📌 실행 방법
1. 이 저장소를 클론합니다.
2. `./mvnw spring-boot:run` 또는 IDE에서 `TodoServerApplication`을 실행합니다.
3. Postman을 통해 `http://localhost:8080/auth/signup` 또는 `/auth/login`으로 요청을 보냅니다.