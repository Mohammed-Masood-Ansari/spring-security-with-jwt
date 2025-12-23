package com.tcs.spring_boot_mapping.one_to_one.security.service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.tcs.spring_boot_mapping.one_to_one.security.entity.User;
import com.tcs.spring_boot_mapping.one_to_one.security.repository.UserRepository;

@Service
public class UserService {

	
	private final UserRepository repository;

	public UserService(UserRepository repository) {
		super();
		this.repository = repository;
	}
	
	
	public User saveUserDao(User user) {
		return repository.save(user);
	}
	
	public User getUserByIdDao(int userId) {
		
		return repository.findById(userId)
				.orElseThrow(()->new UsernameNotFoundException("given user id is not found"));
	}
}
