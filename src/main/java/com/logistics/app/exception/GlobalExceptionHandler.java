package com.logistics.app.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public Map<String,Object> handleNotFound(ResourceNotFoundException ex){
		
		Map<String,Object>error=new HashMap<>();
		error.put("success", false);
		error.put("message", ex.getStackTrace());
		return error;
		
	}
}
