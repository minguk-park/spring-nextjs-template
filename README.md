# Spring Practice - 게시판 프로젝트

Spring Boot 기반 게시판 프로젝트

## 기술 스택

- Spring Boot 4.0.2
- JDK 25
- Gradle 9.3.0
- MySQL 8.0
- JPA (Hibernate)

## 로컬 개발 환경 설정

### 1. MySQL DB 생성

```bash
mysql -u root -e "CREATE DATABASE IF NOT EXISTS spring_board DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
```

### 2. 설정 파일 생성

```bash
cp src/main/resources/application-local.properties.example src/main/resources/application-local.properties
```

본인 DB 정보에 맞게 수정

### 3. 실행

```bash
./gradlew bootRun
```

http://localhost:8080 접속

## 서버 배포 (Docker)

### 1. 프로젝트 클론

```bash
cd ~/workspace
git clone <레포 URL> spring-practice
cd spring-practice
```

### 2. 환경변수 설정

```bash
cp .env.example .env
```

`.env` 파일에 비밀번호 입력

### 3. DB 생성

```bash
docker exec mariadb-db-1 mysql -u root -p'비밀번호' -e "CREATE DATABASE IF NOT EXISTS spring_board DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
```

### 4. 배포

```bash
docker compose up --build -d
```

`https://spring.modakmodak.com` 접속 확인

## 프로젝트 구조

```
src/main/java/com/example/spring_practice/
├── SpringPracticeApplication.java
└── controller/
    └── HelloController.java
```
