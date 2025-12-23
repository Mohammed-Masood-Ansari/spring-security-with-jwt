package com.tcs.spring_boot_mapping.one_to_one.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.spring_boot_mapping.one_to_one.security.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	Optional<User>  findByUsername(String username);
	
}
