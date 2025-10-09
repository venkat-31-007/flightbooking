package com.ey.security;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration

@EnableMethodSecurity

public class SecurityConfig {

	@Autowired

	private JwtAuthenticationFilter jwtAuthFilter;

	@Autowired

	private UserDetailsService userDetailsService;

	@Bean

	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http

				.csrf(csrf -> csrf.disable())

				.cors(cors -> cors.configurationSource(corsConfigurationSource()))

				.authorizeHttpRequests(auth -> auth

						.requestMatchers("/api/auth/**").permitAll()
						
						.requestMatchers(HttpMethod.GET,"/api/flights/**").permitAll()

						.requestMatchers(HttpMethod.POST,"/api/flights/add").hasRole("ADMIN")

						.requestMatchers(HttpMethod.DELETE,"/api/flights/delete/{flightId}").hasRole("ADMIN")

						.requestMatchers(HttpMethod.PUT,"/api/flights/update/{flightId}").hasRole("ADMIN")

						.requestMatchers(HttpMethod.POST,"/api/inquiries").hasRole("USER")

						.requestMatchers(HttpMethod.GET,"/api/inquiries/my").hasRole("USER")
						
						.requestMatchers(HttpMethod.POST,"/api/inquiries/*/passengers").hasRole("USER")
						
						.requestMatchers(HttpMethod.PUT,"/api/inquiries/*/status").hasRole("ADMIN")
						
						.requestMatchers(HttpMethod.GET,"/api/inquiries").hasRole("ADMIN")
						
						.requestMatchers(HttpMethod.GET,"/api/inquiries/**").hasAnyRole("USER","ADMIN")
						
						.requestMatchers(HttpMethod.DELETE,"/api/inquiries/{inquiryId}").hasAnyRole("USER","ADMIN")
						
						.requestMatchers(HttpMethod.POST,"/api/bookings/create/**").hasRole("USER")
						
						.requestMatchers(HttpMethod.GET,"/api/bookings/my").hasRole("USER")
						
						.requestMatchers(HttpMethod.GET,"/api/bokings").hasRole("ADMIN")
						
						.requestMatchers(HttpMethod.PUT,"/api/bokings/*/status").hasRole("ADMIN")
						
						.requestMatchers(HttpMethod.DELETE,"/api/bokings/**").hasRole("USER")
						
						.anyRequest().authenticated()
						

				)

				.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();

	}

	@Bean

	public CorsConfigurationSource corsConfigurationSource() {

		CorsConfiguration configuration = new CorsConfiguration();

		configuration.setAllowedOrigins(List.of("http://localhost:3000"));

		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));

		configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));

		configuration.setAllowCredentials(true);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

		source.registerCorsConfiguration("/**", configuration);

		return source;

	}

	@Bean

	public AuthenticationProvider authenticationProvider() {

		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();

		provider.setUserDetailsService(userDetailsService);

		provider.setPasswordEncoder(passwordEncoder());

		return provider;

	}

	@Bean

	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {

		return config.getAuthenticationManager();

	}

	@Bean

	public PasswordEncoder passwordEncoder() {

		return new BCryptPasswordEncoder();

	}

}
