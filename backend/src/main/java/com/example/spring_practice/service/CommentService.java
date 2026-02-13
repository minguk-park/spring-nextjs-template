package com.example.spring_practice.service;

import com.example.spring_practice.dto.CommentRequestDto;
import com.example.spring_practice.dto.CommentResponseDto;
import com.example.spring_practice.entity.Comment;
import com.example.spring_practice.entity.Post;
import com.example.spring_practice.repository.CommentRepository;
import com.example.spring_practice.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

	private final CommentRepository commentRepository;
	private final PostRepository postRepository;

	public List<CommentResponseDto> findByPostId(Long postId) {
		return commentRepository.findByPostIdOrderByCreatedAtDesc(postId).stream()
				.map(CommentResponseDto::new)
				.toList();
	}

	@Transactional
	public CommentResponseDto create(Long postId, CommentRequestDto requestDto) {
		Post post = postRepository.findById(postId)
				.orElseThrow(() -> new RuntimeException("Post not found with id: " + postId));
		Comment comment = requestDto.toEntity(post);
		return new CommentResponseDto(commentRepository.save(comment));
	}

	@Transactional
	public CommentResponseDto update(Long id, CommentRequestDto requestDto) {
		Comment comment = commentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Comment not found with id: " + id));
		comment.setContent(requestDto.getContent());
		comment.setAuthor(requestDto.getAuthor());
		return new CommentResponseDto(commentRepository.save(comment));
	}

	@Transactional
	public void delete(Long id) {
		Comment comment = commentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Comment not found with id: " + id));
		commentRepository.delete(comment);
	}
}
