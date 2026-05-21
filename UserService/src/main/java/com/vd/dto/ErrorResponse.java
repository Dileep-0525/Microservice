package com.vd.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

	private boolean success;
	private String message;
	private int statusCode;
	private List<String> errors;
	private LocalDateTime timestamp;

}
