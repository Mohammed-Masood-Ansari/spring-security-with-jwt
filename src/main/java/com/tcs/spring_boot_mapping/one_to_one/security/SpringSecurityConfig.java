package com.tcs.spring_boot_mapping.one_to_one.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.tcs.spring_boot_mapping.one_to_one.security.jwt.JwtAuthenticationFilter;
import com.tcs.spring_boot_mapping.one_to_one.security.jwt.JwtUtil;
import com.tcs.spring_boot_mapping.one_to_one.security.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfig {

	private final CustomUserDetailsService detailsService;
    private final JwtUtil jwtUtil;
	

	

	public SpringSecurityConfig(CustomUserDetailsService detailsService, JwtUtil jwtUtil) {
		super();
		this.detailsService = detailsService;
		this.jwtUtil = jwtUtil;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticationFilter jwtFilter) throws Exception {

	    http
	        .csrf(cs -> cs.disable()) // Disable CSRF for APIs
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/person/**", "/user/**", "/auth/**").permitAll() // Public endpoints
	            .requestMatchers("/getUser/**", "/country-states/**").hasRole("USER") // Protected endpoints
	            .anyRequest().authenticated() // All other requests require authentication
	        )
	        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class); // Add JWT filter

	    return http.build();
	}


//	@Bean
//	public UserDetailsService userDetailsService() {
//		
//		UserDetails user1 = User.builder()
//				.username("Ayushi")
//				.password(passwordEncoder().encode("ayushi@123"))
//				.roles("ADMIN")
//				.build();
//		
//		UserDetails user2 = User.builder()
//				.username("Rohit")
//				.password(passwordEncoder().encode("rohit@123"))
//				.roles("USER")
//				.build();
//		
//		return new InMemoryUserDetailsManager(user1,user2);
//	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
