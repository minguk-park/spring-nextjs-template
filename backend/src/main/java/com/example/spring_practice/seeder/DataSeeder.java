package com.example.spring_practice.seeder;

import com.example.spring_practice.entity.Comment;
import com.example.spring_practice.entity.Post;
import com.example.spring_practice.repository.CommentRepository;
import com.example.spring_practice.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"local", "docker"})
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

	private final PostRepository postRepository;
	private final CommentRepository commentRepository;

	@Override
	public void run(String... args) {
		if (postRepository.count() > 0) {
			return;
		}

		Post post1 = createPost("Spring Boot 시작하기",
			"Spring Boot는 Java 기반의 웹 프레임워크입니다.\n\n간단한 설정으로 빠르게 웹 애플리케이션을 만들 수 있습니다.\n\nSpring Boot의 주요 특징:\n- 내장 톰캣 서버\n- 자동 설정 (Auto Configuration)\n- 스타터 의존성으로 간편한 라이브러리 관리",
			"minguk");

		Post post2 = createPost("Next.js로 프론트엔드 만들기",
			"Next.js는 React 기반의 프레임워크로, SSR과 파일 기반 라우팅을 지원합니다.\n\n주요 기능:\n- App Router (파일 기반 라우팅)\n- Server Component (서버에서 렌더링)\n- Tailwind CSS 기본 지원",
			"minguk");

		Post post3 = createPost("Docker로 배포하기",
			"Docker Compose를 사용하면 백엔드와 프론트엔드를 한 번에 배포할 수 있습니다.\n\ndocker-compose.yml 하나로 모든 서비스를 관리할 수 있어 편리합니다.",
			"minguk");

		createComment("좋은 글이네요!", "user1", post1);
		createComment("Spring Boot 입문에 도움이 됐습니다.", "user2", post1);
		createComment("Next.js 최고!", "user1", post2);

		System.out.println("=== 시드 데이터 입력 완료 ===");
	}

	private Post createPost(String title, String content, String author) {
		Post post = new Post();
		post.setTitle(title);
		post.setContent(content);
		post.setAuthor(author);
		return postRepository.save(post);
	}

	private void createComment(String content, String author, Post post) {
		Comment comment = new Comment();
		comment.setContent(content);
		comment.setAuthor(author);
		comment.setPost(post);
		commentRepository.save(comment);
	}
}
