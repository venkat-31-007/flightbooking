package com.ey.dto;

import com.ey.enums.Role;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class RegisterRequest {
	private String username;
	private String email;
	private String password;
	  @Enumerated(EnumType.STRING)
	    private Role role;
	public RegisterRequest() {
		super();
	}
	
	public RegisterRequest(String username, String email, String password, Role role) {
		super();
		this.username = username;
		this.email = email;
		this.password = password;
		this.role = role;
	}

	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}
	
}
