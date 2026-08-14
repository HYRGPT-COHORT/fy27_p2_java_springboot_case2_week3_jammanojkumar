package com.example.demo.entity;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
 
@Entity
@Table(name="user")
public class User {
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="user_id")
	private Integer userId;
	
	 @NotBlank(message = "Email is Required")
	 @Column(name = "name", nullable = false)
     private String name;
	 
	 @Email(message = "Enter a valid Email ID")
	 @NotBlank(message = "Email is Required")
	 @Column(name = "email", nullable = false, unique = true)
	 private String email;
 
	 @NotBlank(message = "Password is Required")
	 @Column(name = "password", nullable = false)
     private String password;
 
	 @NotBlank(message = "Profile is Required")
	  @Column(name = "profile")
	   private String profile;   
 
	  @Enumerated(EnumType.STRING)
	  @Column(name = "role", nullable = false, length = 30)
	  private Role role;
	  
	  public User() {
		super();
		// TODO Auto-generated constructor stub
	  }
 
	  public User(Integer userId, String name, String email, String password, String profile, Role role) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.profile = profile;
		this.role = role;
	  }
 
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
 
	  @Override
	  public String toString() {
		return "User [userId=" + userId + ", name=" + name + ", email=" + email + ", password=" + password
				+ ", profile=" + profile + ", role=" + role + "]";
	  }
	  
	  
}