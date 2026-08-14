package com.example.demo.service;
 
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.client.IssueClient;
import com.example.demo.dto.IssueDTO;
import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.ProjectResponseDTO;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.entity.User;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.InvalidCredentialsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;

// The UserServiceImpl class implements the UserService interface and provides the business logic for user-related operations. 
@Service
 
public class UserServiceImpl implements UserService {
 
    private final UserRepository userRepository;
    private final IssueClient issueClient;
    private final PasswordEncoder passwordEncoder;
    private final RestTemplate restTemplate;

 
    public UserServiceImpl(UserRepository userRepository, IssueClient issueClient, PasswordEncoder passwordEncoder, RestTemplate restTemplate) {
        this.userRepository = userRepository;
        this.issueClient = issueClient;
        this.passwordEncoder = passwordEncoder;
		this.restTemplate = restTemplate;
    }
    
    @Override
    public UserResponseDTO createUser(UserRequestDTO request) throws DuplicateResourceException {
        // Prevent duplicate email registration
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "User already exists with email: " + request.getEmail());
        }
 
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setProfile(request.getProfile());
        user.setRole(request.getRole());
 
        User saved = userRepository.save(user);
        return mapToResponse(saved);
    }
 
    @Override
    public UserResponseDTO login(LoginRequestDTO request) throws ResourceNotFoundException, InvalidCredentialsException {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No user found with email: " + request.getEmail()));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        
        return mapToResponse(user);
    }
 
    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
 
    @Override
    public UserResponseDTO getUserById(Integer userId) throws ResourceNotFoundException {
        User user = findUserOrThrow(userId);
        return mapToResponse(user);
    }
 
    @Override
    public List<IssueDTO> getIssuesByUserId(Integer userId) throws ResourceNotFoundException {
        // Ensure the user exists before calling Issue Service
        findUserOrThrow(userId);
        return issueClient.getIssuesByAssignee(userId);
    }
 
    @Override
    public List<IssueDTO> getIssuesByUsername(String username) throws ResourceNotFoundException {
        User user = userRepository.findByName(username)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No user found with username: " + username));
        return issueClient.getIssuesByAssignee(user.getUserId());
    }
 

	@Override
	public List<ProjectResponseDTO> getProjectsByOwner(Integer ownerId)
	        throws ResourceNotFoundException {
	
	    // Confirm that the owner exists in User Service
	    findUserOrThrow(ownerId);
	
	    ProjectResponseDTO[] projects = restTemplate.getForObject(
	            "http://project-service/api/projects/owner/{ownerId}",
	            ProjectResponseDTO[].class,
	            ownerId);
	
	    return projects == null
	            ? List.of()
	            : Arrays.asList(projects);
		}
 
    private User findUserOrThrow(Integer userId) throws ResourceNotFoundException {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No user found with id: " + userId));
    }
 
    private UserResponseDTO mapToResponse(User user) {
        return new UserResponseDTO(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getProfile(),
                user.getRole());
    }
    
}
 