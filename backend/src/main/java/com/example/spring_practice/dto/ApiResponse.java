package com.example.spring_practice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

	private final int status;
	private final String message;
	private final T data;
	private final String code;
	private final Object errors;

	private ApiResponse(int status, String message, T data, String code, Object errors) {
		this.status = status;
		this.message = message;
		this.data = data;
		this.code = code;
		this.errors = errors;
	}

	public static <T> ApiResponse<T> success(T data) {
		return new ApiResponse<>(200, "success", data, null, null);
	}

	public static <T> ApiResponse<T> success(int status, T data) {
		return new ApiResponse<>(status, "success", data, null, null);
	}

	public static <T> ApiResponse<T> error(int status, String code, String message) {
		return new ApiResponse<>(status, message, null, code, null);
	}

	public static <T> ApiResponse<T> error(int status, String code, String message, Object errors) {
		return new ApiResponse<>(status, message, null, code, errors);
	}
}
