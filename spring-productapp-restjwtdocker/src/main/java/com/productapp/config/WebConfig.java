package com.productapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

//annotate with configuration and enablewebsecurity
@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
public class WebConfig {
	

	private final JwtAuthenticationEntryPoint authenticationEntryPoint;
	private final JwtRequestFilter requestFilter;

	// authentication bean
	@Bean
	AuthenticationManager authManager(AuthenticationConfiguration config)throws Exception{
		return config.getAuthenticationManager();
	}
	
	// password encoder bean
	@Bean
	PasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}

	// authorization bean
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http)throws Exception{
		return http
			.csrf(csrf->csrf.disable())
		    .authorizeHttpRequests(authorize->
		       authorize
		       	.requestMatchers("/register","/login").permitAll()
		       	.requestMatchers(HttpMethod.POST, "/product-api/v1/products/**"
		       			                          ,"/product-api/v1/categories/**"
		       			                          ,"/product-api/v1/brands/**").hasAuthority("ADMIN")
		    	.requestMatchers(HttpMethod.PUT, "/product-api/v1/products/**"
		    			 			,"/product-api/v1/categories/**"
		    			 			,"/product-api/v1/brands/**").hasAuthority("ADMIN")
		    	.requestMatchers(HttpMethod.DELETE, "/product-api/v1/products/**"
		    			 		,"/product-api/v1/categories/**"
	                            ,"/product-api/v1/brands/**").hasAuthority("ADMIN")
		    	.requestMatchers(HttpMethod.GET, "/product-api/v1/products/**"
		    			      ,"/product-api/v1/categories/**"
	                          ,"/product-api/v1/brands/**").hasAnyAuthority("ADMIN","USER")
		       	.anyRequest().authenticated()
		      )
		    // handle exception
			.exceptionHandling(configurer -> configurer.authenticationEntryPoint(authenticationEntryPoint))
			// handle session
			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			// call the filter before this
			.addFilterBefore(requestFilter, UsernamePasswordAuthenticationFilter.class).build();
	}
	
	

}