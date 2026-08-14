package com.example.demo.service;
 
import java.util.List;
 
import com.example.demo.dto.IssueDTO;
import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.ProjectResponseDTO;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.InvalidCredentialsException;
import com.example.demo.exception.ResourceNotFoundException;
 
public interface UserService {
 
	 UserResponseDTO createUser(UserRequestDTO request) throws DuplicateResourceException;
 
	    UserResponseDTO login(LoginRequestDTO request) throws ResourceNotFoundException, InvalidCredentialsException;
 
	    List<UserResponseDTO> getAllUsers();
 
	    UserResponseDTO getUserById(Integer userId) throws ResourceNotFoundException;
 
	    // Inter-service: issues assigned to a user by ID
	    List<IssueDTO> getIssuesByUserId(Integer userId) throws ResourceNotFoundException;
 
	    // Inter-service: issues assigned to a user by username
	    List<IssueDTO> getIssuesByUsername(String username) throws ResourceNotFoundException;
	    
	    List<ProjectResponseDTO> getProjectsByOwner(Integer ownerId) throws ResourceNotFoundException;
}
