package com.tcs.spring_boot_mapping.one_to_one.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.spring_boot_mapping.one_to_one.security.entity.User;
import com.tcs.spring_boot_mapping.one_to_one.security.service.UserService;

@RestController
@RequestMapping(value = "/getUser")
public class GetUserController {

	private final UserService service;

	public GetUserController(UserService service) {
		super();
		this.service = service;
	}
	
	@GetMapping(value = "/ById/{userId}")
	public User getUserByIdController(@PathVariable(name = "userId") int userId) {
		
		return service.getUserByIdDao(userId);
	}
}
