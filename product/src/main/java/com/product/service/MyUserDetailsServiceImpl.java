package com.product.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.product.entity.User;
import com.product.repository.UserRepository;

@Service
public class MyUserDetailsServiceImpl implements MyUserDetailsService {
//public class MyUserDetailsServiceImpl implements MyUserDetailsService,UserDetailsService {

	@Autowired
	private UserRepository userRepository;

	@Override 
	public User createUser(User user) {
		user.setPassword(new BCryptPasswordEncoder(12).encode(user.getPassword()));
		return userRepository.save(user);
	}



//	@Override
//	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//
//		Optional<User> user=userRepository.findByUserName(username);
//		if(user.isEmpty()) {
//			throw new UsernameNotFoundException("User not found with username: "+username);			
//		} 
//		return new UserPrinciple(user.get());
//	}

}
