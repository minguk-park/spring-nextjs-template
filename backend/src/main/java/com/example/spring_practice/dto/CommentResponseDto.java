package com.example.spring_practice.dto;

import com.example.spring_practice.entity.Comment;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class CommentResponseDto {

	private final Long id;
	private final String content;
	private final String author;
	private final Long postId;
	private final LocalDateTime createdAt;

	public CommentResponseDto(Comment comment) {
		this.id = comment.getId();
		this.content = comment.getContent();
		this.author = comment.getAuthor();
		this.postId = comment.getPost().getId();
		this.createdAt = comment.getCreatedAt();
	}
}
