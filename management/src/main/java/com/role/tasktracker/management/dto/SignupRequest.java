package com.role.tasktracker.management.dto;

import lombok.Data;

@Data
public class SignupRequest {
	
	private String name;
    private String email;
    private String password;
    private String role;

}
