package com.training.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
		       	.requestMatchers("/greet/**").hasAuthority("ADMIN")
		       	.requestMatchers("/show").hasAnyAuthority("ADMIN","USER")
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