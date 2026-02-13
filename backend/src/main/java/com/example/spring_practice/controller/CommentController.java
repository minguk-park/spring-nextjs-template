package com.example.spring_practice.controller;

import com.example.spring_practice.dto.ApiResponse;
import com.example.spring_practice.dto.CommentRequestDto;
import com.example.spring_practice.dto.CommentResponseDto;
import com.example.spring_practice.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {

	private final CommentService commentService;

	@GetMapping("/posts/{postId}/comments")
	public ResponseEntity<ApiResponse<List<CommentResponseDto>>> index(@PathVariable Long postId) {
		return ResponseEntity.ok(ApiResponse.success(commentService.findByPostId(postId)));
	}

	@PostMapping("/posts/{postId}/comments")
	public ResponseEntity<ApiResponse<CommentResponseDto>> store(@PathVariable Long postId, @Valid @RequestBody CommentRequestDto requestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(201, commentService.create(postId, requestDto)));
	}

	@PutMapping("/comments/{id}")
	public ResponseEntity<ApiResponse<CommentResponseDto>> update(@PathVariable Long id, @Valid @RequestBody CommentRequestDto requestDto) {
		return ResponseEntity.ok(ApiResponse.success(commentService.update(id, requestDto)));
	}

	@DeleteMapping("/comments/{id}")
	public ResponseEntity<ApiResponse<Void>> destroy(@PathVariable Long id) {
		commentService.delete(id);
		return ResponseEntity.ok(ApiResponse.success(null));
	}
}
