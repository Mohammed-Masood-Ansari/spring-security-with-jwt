package com.tcs.spring_boot_mapping.one_to_one.security.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.tcs.spring_boot_mapping.one_to_one.security.entity.Role;
import com.tcs.spring_boot_mapping.one_to_one.security.entity.User;
import com.tcs.spring_boot_mapping.one_to_one.security.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	
	private final UserRepository userRepository;
	
	

	public CustomUserDetailsService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}



	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User user=userRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("given user name is not found"));
		
		System.out.println("username = "+user.getUsername());
		System.out.println("role = "+user.getRoles());
		
		Set<Role> roles = user.getRoles();
		
		Set<GrantedAuthority> authorities=roles.stream()
				.map(role->new SimpleGrantedAuthority(role.getName()))
				.collect(Collectors.toSet());
		
		return new org.springframework.security.core.userdetails
		.User(user.getUsername(), user.getPassword(), authorities);
	}

}
