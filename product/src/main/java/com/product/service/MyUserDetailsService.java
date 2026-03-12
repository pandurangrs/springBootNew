package com.product.service;

import com.product.entity.User;

public interface MyUserDetailsService {

	User createUser(User user);

//	UserDetails loadUserByUsername(String userName);

}
