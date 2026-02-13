package com.example.spring_practice.dto;

import com.example.spring_practice.entity.Comment;
import com.example.spring_practice.entity.Post;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CommentRequestDto {

	@NotBlank(message = "댓글 내용은 필수입니다")
	private String content;

	@NotBlank(message = "작성자는 필수입니다")
	@Size(max = 100, message = "작성자는 100자 이내여야 합니다")
	private String author;

	public Comment toEntity(Post post) {
		Comment comment = new Comment();
		comment.setContent(this.content);
		comment.setAuthor(this.author);
		comment.setPost(post);
		return comment;
	}
}
