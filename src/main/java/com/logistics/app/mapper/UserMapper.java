package com.logistics.app.mapper;

import com.logistics.app.dto.request.UserRequest;
import com.logistics.app.dto.response.UserResponse;
import com.logistics.app.entity.User;

public class UserMapper {

	
	public static User toEntity(UserRequest request) {
		
		User user=new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		return user;
		
	}
	
	public static UserResponse toResponse(User user) {
		
		UserResponse res=new UserResponse();
		res.setId(user.getId());
		res.setName(user.getName());
		res.setEmail(user.getEmail());
		return res;
		
	}
}
