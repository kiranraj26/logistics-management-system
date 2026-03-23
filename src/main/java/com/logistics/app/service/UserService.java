package com.logistics.app.service;

import java.util.List;

import com.logistics.app.dto.request.UserRequest;
import com.logistics.app.dto.response.UserResponse;

public interface UserService {
	
	UserResponse createUser(UserRequest request);
	
	UserResponse getUserById(Long id);
	
	List<UserResponse> getAllUsers();
	
	UserResponse updateUser(Long id,UserRequest request);
	
	void deleteUser(Long id);

}
