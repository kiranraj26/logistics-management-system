package com.logistics.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.logistics.app.dto.common.ApiResponse;
import com.logistics.app.dto.request.UserRequest;
import com.logistics.app.dto.response.UserResponse;
import com.logistics.app.repository.UserRepository;
import com.logistics.app.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService=userService;
	}
	
//	@PostMapping
//	public UserResponse createUser(@RequestBody UserRequest request) {
//		return userService.createUser(request);
//	}
	
	@PostMapping
	public ApiResponse<UserResponse> createUser(@Valid @RequestBody UserRequest request){
		return new ApiResponse<>(true,"User created Successfully",userService.createUser(request));
		
	}
	
	
	@GetMapping("/id")
	public UserResponse getUser(@PathVariable Long id) {
		return userService.getUserById(id);
	}
	
	@GetMapping
	public List<UserResponse> getAllUsers(){
		return userService.getAllUsers();
	}
	
	@PutMapping("/{id}")
	public UserResponse updateUser(@PathVariable Long id,@RequestBody UserRequest request) {
		return userService.updateUser(id, request);
	}
	
	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
	}
}
