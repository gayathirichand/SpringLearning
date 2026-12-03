package com.productapp.config;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.productapp.service.JwtUserServiceImpl;
import com.productapp.util.JwtTokenUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class JwtRequestFilter extends OncePerRequestFilter {


	final JwtTokenUtil tokenUtil;
	final JwtUserServiceImpl userService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// check if the request has the header with the name authorization
		String header = request.getHeader("Authorization");

		String token = null;
		String username = null;
		// check if the header is not null and has the value starting with Bearer
//		Authorization  Bearer esy123fty
		if (header != null && header.startsWith("Bearer")) {
			// get the token using substring
			token = header.substring(7);
			// get the username from the token
			username = tokenUtil.getUsernameFromToken(token);
		} else {
			logger.warn("invalid token");
		}
		System.out.println(username);
		// if the username is not null and the context is not set
		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			System.out.println("hello"+username);
			// check username is available in the database
			UserDetails userDetails = userService.loadUserByUsername(username);
			// validate the token fro signature, expiry
			boolean validToken = tokenUtil.validateToken(token, userDetails);
			System.out.println(validToken);
			// if th e token is valid
			if (validToken) {
				// create an authentication token
				UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
						userDetails, null, userDetails.getAuthorities());
				// set this token to the context
				SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			}
		}

		System.out.println("I am here in filter....");

		filterChain.doFilter(request, response);

	}

}