package com.example.demo.controller;

import java.util.List; 
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.example.demo.dto.IssueDTO;
import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.InvalidCredentialsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.service.UserService;
 
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.dto.ProjectResponseDTO;
 
@RestController
@RequestMapping("/api/users")
@Tag(name = "User Service", description = "APIs for managing users")
public class UserController {
 
    private final UserService userService;
 
    // Constructor injection (replaces @RequiredArgsConstructor)
    public UserController(UserService userService) {
        this.userService = userService;
    }
 
    
    @Operation(summary = "Create a new user (Sign Up)")
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "User created successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid User data"
        )
    })
  
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO request) throws DuplicateResourceException {
        return new ResponseEntity<>(userService.createUser(request), HttpStatus.CREATED);
    }
 
    @Operation(summary = "Authenticate a user (Login)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Login successful"),
        @ApiResponse(responseCode = "400", description = "Invalid login data"),
        @ApiResponse(responseCode = "401", description = "Invalid credentials"),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) throws ResourceNotFoundException, InvalidCredentialsException {
        return ResponseEntity.ok(userService.login(request));
    }
 
    @Operation(summary = "Retrieve all users")
    @ApiResponse(
    	    responseCode = "200",
    	    description = "Users retrieved successfully"
    	)
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
 
    @Operation(summary = "Retrieve a user by ID")
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Integer userId) throws ResourceNotFoundException {
        return ResponseEntity.ok(userService.getUserById(userId));
    }
 
    

	@GetMapping("/{userId}/projects")
	public ResponseEntity<List<ProjectResponseDTO>> getProjectsByOwner(
	        @PathVariable Integer userId)
	        throws ResourceNotFoundException {
	
	    return ResponseEntity.ok(
	            userService.getProjectsByOwner(userId));
	}
    
    @Operation(summary = "Retrieve issues assigned to a user by ID (inter-service)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Issues retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    @GetMapping("/{userId}/issues")
    public ResponseEntity<List<IssueDTO>> getIssuesByUserId(@PathVariable Integer userId) throws ResourceNotFoundException {
        return ResponseEntity.ok(userService.getIssuesByUserId(userId));
    }
 
    @Operation(summary = "Retrieve issues assigned to a user by username (inter-service)")
    @GetMapping("/username/{username}/issues")
    public ResponseEntity<List<IssueDTO>> getIssuesByUsername(@PathVariable String username) throws ResourceNotFoundException {
        return ResponseEntity.ok(userService.getIssuesByUsername(username));
    }
}