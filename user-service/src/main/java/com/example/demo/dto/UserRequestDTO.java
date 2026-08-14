package com.example.demo.dto;
 
import com.example.demo.entity.Role;
 
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
 
public class UserRequestDTO {
 
	
	@NotBlank(message = "Name is required")
    private String name;
 
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be a valid format")
    private String email;
 
    @NotBlank(message = "Password is required")
    private String password;
 
    private String profile;   
 
    @NotNull(message = "Role is required")
    private Role role;
 
	public String getName() {
		return name;
	}
 
	public void setName(String name) {
		this.name = name;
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
 
	public String getProfile() {
		return profile;
	}
 
	public void setProfile(String profile) {
		this.profile = profile;
	}
 
	public Role getRole() {
		return role;
	}
 
	public void setRole(Role role) {
		this.role = role;
	}
    
    
}
