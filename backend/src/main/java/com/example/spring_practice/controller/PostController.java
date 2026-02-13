package com.example.spring_practice.controller;

import com.example.spring_practice.dto.ApiResponse;
import com.example.spring_practice.dto.PostRequestDto;
import com.example.spring_practice.dto.PostResponseDto;
import com.example.spring_practice.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

	private final PostService postService;

	@GetMapping
	public ResponseEntity<ApiResponse<Page<PostResponseDto>>> index(@PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {
		return ResponseEntity.ok(ApiResponse.success(postService.findAll(pageable)));
	}

	@GetMapping("/author/{author}")
	public ResponseEntity<ApiResponse<List<PostResponseDto>>> findByAuthor(@PathVariable String author) {
		return ResponseEntity.ok(ApiResponse.success(postService.findByAuthor(author)));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<PostResponseDto>> show(@PathVariable Long id) {
		return ResponseEntity.ok(ApiResponse.success(postService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<PostResponseDto>> store(@Valid @RequestBody PostRequestDto requestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(201, postService.create(requestDto)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<PostResponseDto>> update(@PathVariable Long id, @Valid @RequestBody PostRequestDto requestDto) {
		return ResponseEntity.ok(ApiResponse.success(postService.update(id, requestDto)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> destroy(@PathVariable Long id) {
		postService.delete(id);
		return ResponseEntity.ok(ApiResponse.success(null));
	}
}
