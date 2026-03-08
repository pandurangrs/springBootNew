package com.product.service;

import org.springframework.security.core.userdetails.UserDetails;

import com.product.entity.User;

public interface MyUserDetailsService {

	User createUser(User user);

	UserDetails loadUserByUsername(String userName);

}
