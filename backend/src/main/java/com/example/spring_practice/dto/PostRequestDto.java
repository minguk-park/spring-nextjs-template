package com.example.spring_practice.dto;

import com.example.spring_practice.entity.Post;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PostRequestDto {

	@NotBlank(message = "제목은 필수입니다")
	@Size(max = 255, message = "제목은 255자 이내여야 합니다")
	private String title;

	private String content;

	@NotBlank(message = "작성자는 필수입니다")
	@Size(max = 100, message = "작성자는 100자 이내여야 합니다")
	private String author;

	public Post toEntity() {
		Post post = new Post();
		post.setTitle(this.title);
		post.setContent(this.content);
		post.setAuthor(this.author);
		return post;
	}
}
