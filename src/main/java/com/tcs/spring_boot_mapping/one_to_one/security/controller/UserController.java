package com.tcs.spring_boot_mapping.one_to_one.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.spring_boot_mapping.one_to_one.security.entity.User;
import com.tcs.spring_boot_mapping.one_to_one.security.jwt.JwtUtil;
import com.tcs.spring_boot_mapping.one_to_one.security.service.UserService;

@RestController
@RequestMapping(value = "/user")
public class UserController {


	private final UserService userService;
	
	private final PasswordEncoder passwordEncoder;
	
	private final AuthenticationManager authenticationManager;
	
	private final JwtUtil jwtUtil;

	
	


	public UserController(UserService userService, PasswordEncoder passwordEncoder,
			AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
		super();
		this.userService = userService;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
	}


	@PostMapping(value = "/userSave")
	public User saveUserDao(@RequestBody User user) {
		
		String encodedPass=passwordEncoder.encode(user.getPassword());
		
		user.setPassword(encodedPass);
		
		return userService.saveUserDao(user);
	}
	
	
	@PostMapping("/login/{userName}/{userPassword}")
	public String loginUser(@PathVariable(value = "userName") String userName,
		 @PathVariable(name = "userPassword") String userPassword) {
		
		Authentication authentication=authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(userName, userPassword)
				);
		
		 if (authentication.isAuthenticated()) {
	            return jwtUtil.generateToken(userName); // Generate JWT token
	        }
		 
		return "Invalid credentials"; 
	}
}
