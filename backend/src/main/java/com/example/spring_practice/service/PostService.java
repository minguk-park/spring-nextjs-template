package com.example.spring_practice.service;

import com.example.spring_practice.dto.PostRequestDto;
import com.example.spring_practice.dto.PostResponseDto;
import com.example.spring_practice.entity.Post;
import com.example.spring_practice.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

	private final PostRepository postRepository;

	public Page<PostResponseDto> findAll(Pageable pageable) {
		return postRepository.findAll(pageable)
				.map(PostResponseDto::new);
	}

	public PostResponseDto findById(Long id) {
		Post post = postRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
		return new PostResponseDto(post);
	}

	public List<PostResponseDto> findByAuthor(String author) {
		return postRepository.findByAuthor(author).stream()
				.map(PostResponseDto::new)
				.toList();
	}

	@Transactional
	public PostResponseDto create(PostRequestDto requestDto) {
		Post post = requestDto.toEntity();
		return new PostResponseDto(postRepository.save(post));
	}

	@Transactional
	public PostResponseDto update(Long id, PostRequestDto requestDto) {
		Post post = postRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
		post.setTitle(requestDto.getTitle());
		post.setContent(requestDto.getContent());
		post.setAuthor(requestDto.getAuthor());
		return new PostResponseDto(postRepository.save(post));
	}

	@Transactional
	public void delete(Long id) {
		Post post = postRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
		postRepository.delete(post);
	}
}
