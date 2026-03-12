//package com.product.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.product.dto.UserDTO;
//import com.product.entity.User;
//import com.product.security.JwtUtil;
//import com.product.service.MyUserDetailsService;
//
//@RestController
//@RequestMapping("/users")
//public class UserController {
//
//	@Autowired
//	private MyUserDetailsService myUserDetailsService;
//
//	@Autowired
//	private AuthenticationManager authenticationManager;
//	
//	
//	@Autowired
//	private JwtUtil jwtUtil;
//
//	@PostMapping("/register")
//	public ResponseEntity<User> register(@RequestBody User user) {
//
//		User saveUser = myUserDetailsService.createUser(user);
//
//		return new ResponseEntity<>(saveUser, HttpStatus.CREATED);
//	}
//
//	@PostMapping("/login")
//	public ResponseEntity<String> login(@RequestBody UserDTO user) {
//
//		Authentication authentication = authenticationManager
//				.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));
//
//		SecurityContextHolder.getContext().setAuthentication(authentication);
//		
//		List<String> roles = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
//		UserDetails userDetails=myUserDetailsService.loadUserByUsername(user.getUserName());
//		String token = jwtUtil.generateToken(userDetails.getUsername(), roles);
//		return new ResponseEntity<>(token, HttpStatus.OK);
//	}
//}
