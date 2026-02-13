package com.example.spring_practice.dto;

import com.example.spring_practice.entity.Post;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class PostResponseDto {

	private final Long id;
	private final String title;
	private final String content;
	private final String author;
	private final LocalDateTime createdAt;

	public PostResponseDto(Post post) {
		this.id = post.getId();
		this.title = post.getTitle();
		this.content = post.getContent();
		this.author = post.getAuthor();
		this.createdAt = post.getCreatedAt();
	}
}
