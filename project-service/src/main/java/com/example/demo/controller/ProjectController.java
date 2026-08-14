package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ProjectRequestDTO;
import com.example.demo.dto.ProjectResponseDTO;
import com.example.demo.dto.IssueDTO;
import com.example.demo.service.ProjectService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

  
    @Operation(summary = "Create a new project")
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Project created successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid project data"
        )
    })
    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createProject(
            @Valid @RequestBody ProjectRequestDTO request) {

        return new ResponseEntity<>(
                projectService.createProject(request),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> getProjectById(
            @PathVariable Integer projectId) {

        return ResponseEntity.ok(
                projectService.getProjectById(projectId)
        );
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> updateProject(
            @PathVariable Integer projectId,
            @Valid @RequestBody ProjectRequestDTO request) {

        return ResponseEntity.ok(
                projectService.updateProject(
                        projectId,
                        request));
    }

    @Operation(summary = "Delete a project")
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Project deleted successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Project not found"
        )
    })
    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable Integer projectId) {

        projectService.deleteProject(projectId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<ProjectResponseDTO>> getProjectsByOwner(
            @PathVariable Integer ownerId) {

        return ResponseEntity.ok(
                projectService.getProjectsByOwner(ownerId)
        );
    }
    
    @GetMapping("/projectName/{projectName}/issues")
	public ResponseEntity<List<IssueDTO>> getIssuesByProjectName(
	        @PathVariable String projectName) {
	
	    return ResponseEntity.ok(
	            projectService.getIssuesByProjectName(projectName)
	    );
	}

    
    @GetMapping("/{projectId}/issues")
    public ResponseEntity<List<IssueDTO>> getIssuesByProject(
            @PathVariable Integer projectId) {

        return ResponseEntity.ok(
                projectService.getIssuesByProject(projectId)
        );
    }
    
	
	
}
