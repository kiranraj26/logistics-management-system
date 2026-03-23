package com.logistics.app.service.impl;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.hibernate.validator.internal.util.logging.LoggerFactory;
import org.springframework.stereotype.Service;

import com.logistics.app.dto.request.UserRequest;
import com.logistics.app.dto.response.UserResponse;
import com.logistics.app.entity.User;
import com.logistics.app.exception.ResourceNotFoundException;
import com.logistics.app.mapper.UserMapper;
import com.logistics.app.repository.UserRepository;
import com.logistics.app.service.UserService;
import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

@Service
public class UserServiceImpl implements UserService{

	private final UserRepository userRepository;
//	private static final Logger log =
//	        LoggerFactory.getLogger(UserServiceImpl.class);

//	private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
//	private static final Logger log=LoggerFactory.getLogger(UserServiceImpl.class);
	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository=userRepository;
	}
	public UserResponse createUser(UserRequest request) {
		// TODO Auto-generated method stub
		//log.info("Creating user with email: {}", request.getEmail());
		User user=UserMapper.toEntity(request);
		return UserMapper.toResponse(userRepository.save(user));
	}
	@Override
	public UserResponse getUserById(Long id) {
		User user=userRepository.findById(id)
				.orElseThrow(()->new RuntimeException("User not found"));
		
		// TODO Auto-generated method stub
		return UserMapper.toResponse(user);
	}
	@Override
	public List<UserResponse> getAllUsers() {
		// One of way to stack trace
		try {
			return userRepository.findAll()
					.stream().map(UserMapper::toResponse)
					.collect(Collectors.toList());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return userRepository.findAll()
					.stream().map(UserMapper::toResponse)
					.collect(Collectors.toList());
		
	}
	@Override
	public UserResponse updateUser(Long id, UserRequest request) {
		// TODO Auto-generated method stub

		User user=userRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("User not found"));
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		return UserMapper.toResponse(userRepository.save(user));
	}
	@Override
	public void deleteUser(Long id) {
		// TODO Auto-generated method stub
		userRepository.deleteById(id);
		
	}
	
	

}
