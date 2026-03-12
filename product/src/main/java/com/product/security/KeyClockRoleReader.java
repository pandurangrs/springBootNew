package com.product.security;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

public class KeyClockRoleReader implements Converter<Jwt, Collection<GrantedAuthority>> {

	@Override
	public Collection<GrantedAuthority> convert(Jwt source) {
		Map<String, Object> realmAcces = (Map<String, Object>) source.getClaims().get("realm_access");
		if (realmAcces == null || realmAcces.isEmpty()) {
			return List.of();
		}

		Collection<GrantedAuthority> retrunValue = ((Collection<String>) realmAcces.get("roles")).stream()
				.map(role -> "ROLE_" + role).map(SimpleGrantedAuthority::new).collect(Collectors.toList());

		return retrunValue;

	}

}
