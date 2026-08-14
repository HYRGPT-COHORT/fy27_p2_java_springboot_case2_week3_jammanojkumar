package com.example.demo.dto;
 
import com.example.demo.entity.Role;
 
public class UserResponseDTO {
 
	
	private Integer userId;
    private String name;
    private String email;
    private String profile;
    private Role role;
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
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
	public UserResponseDTO(Integer userId, String name, String email, String profile, Role role) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.profile = profile;
		this.role = role;
	}
	public UserResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}
