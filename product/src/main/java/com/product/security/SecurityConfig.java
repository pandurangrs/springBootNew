package com.product.security;

import java.util.Collection;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
	
	
//	@Autowired
//	private UserDetailsService userDetailsService;
	
//	@Autowired
//	private JwtRequestFilter jwtRequestFilter;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//		http.csrf().disable()
//			.authorizeHttpRequests()
//			.requestMatchers("/api/**").permitAll()
//			.anyRequest().authenticated();

		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(request -> {
			request.requestMatchers("/users/register","/users/login").permitAll();
			request.requestMatchers(HttpMethod.GET, "/api/**").permitAll();
			request.anyRequest().authenticated();

		})
		.oauth2ResourceServer(oauth2 -> oauth2.jwt(jwtspec ->
			jwtspec.jwtAuthenticationConverter(jwtAuthenticationConverter())));
		
		
//		.authenticationProvider(authenticationProvider())
//		.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class)
//		.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//		.httpBasic(Customizer.withDefaults());

		return http.build();
	}
	
	
	private Converter<Jwt, ? extends AbstractAuthenticationToken> jwtAuthenticationConverter() {
		// TODO Auto-generated method stub
		JwtAuthenticationConverter jwtAuthenticationConverter=new JwtAuthenticationConverter();
		jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new KeyClockRoleReader());
		return jwtAuthenticationConverter;
	}
	
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//		UserDetails admin=User.builder()
//				.username("admin")
//				.password(passwordEncoder().encode("admin"))
//				.roles("ADMIN").build();
//		
//		
//		UserDetails seller=User.builder()
//				.username("seller")
//				.password(passwordEncoder().encode("seller"))
//				.roles("SELLER")
//				.build();
//		
//		return new InMemoryUserDetailsManager(admin,seller);
//	}
	
	
//	@Bean
//	public AuthenticationProvider authenticationProvider() {
//		DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
//		provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
//		provider.setUserDetailsService(userDetailsService);
//		return provider;
//	}
//	
//	
//	@Bean 
//	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//		return config.getAuthenticationManager();
//	}
}
