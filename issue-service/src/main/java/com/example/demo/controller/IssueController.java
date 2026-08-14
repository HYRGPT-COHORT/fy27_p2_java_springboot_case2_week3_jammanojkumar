package com.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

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

import com.example.demo.dto.IssueRequestDTO;
import com.example.demo.dto.IssueResponseDTO;
import com.example.demo.service.IssueService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @Operation(summary = "Create a new issue")
    @ApiResponses({
        @ApiResponse(
                responseCode = "201",
                description = "Issue created successfully"),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid issue data"),
        @ApiResponse(
                responseCode = "404",
                description = "Project not found")
    })
    @PostMapping
    public ResponseEntity<IssueResponseDTO> createIssue(
            @Valid @RequestBody IssueRequestDTO request) {

        IssueResponseDTO createdIssue =
                issueService.createIssue(request);

        return new ResponseEntity<>(
                createdIssue,
                HttpStatus.CREATED);
    }

    @Operation(summary = "Retrieve all issues")
    @ApiResponse(
            responseCode = "200",
            description = "Issues retrieved successfully")
    @GetMapping
    public ResponseEntity<List<IssueResponseDTO>> getAllIssues() {

        return ResponseEntity.ok(
                issueService.getAllIssues());
    }

    @Operation(summary = "Retrieve an issue by ID")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Issue retrieved successfully"),
        @ApiResponse(
                responseCode = "404",
                description = "Issue not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<IssueResponseDTO> getIssueById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                issueService.getIssueById(id));
    }

    @Operation(summary = "Update an issue")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Issue updated successfully"),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid issue data"),
        @ApiResponse(
                responseCode = "404",
                description = "Issue or project not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<IssueResponseDTO> updateIssue(
            @PathVariable Integer id,
            @Valid @RequestBody IssueRequestDTO request) {

        return ResponseEntity.ok(
                issueService.updateIssue(
                        id,
                        request));
    }

    @Operation(summary = "Delete an issue by ID")
    @ApiResponses({
        @ApiResponse(
                responseCode = "204",
                description = "Issue deleted successfully"),
        @ApiResponse(
                responseCode = "404",
                description = "Issue not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIssue(
            @PathVariable Integer id) {

        issueService.deleteIssue(id);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Retrieve issues by project ID")
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Issues retrieved successfully"),
        @ApiResponse(
                responseCode = "404",
                description = "Project not found")
    })
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProjectId(
            @PathVariable Integer projectId) {

        return ResponseEntity.ok(
                issueService.getIssuesByProjectId(
                        projectId));
    }

    @Operation(summary = "Retrieve issues by owner ID")
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByOwnerId(
            @PathVariable Integer ownerId) {

        return ResponseEntity.ok(
                issueService.getIssuesByOwnerId(
                        ownerId));
    }

    @Operation(summary = "Retrieve issues by assignee ID")
    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByAssigneeId(
            @PathVariable Integer assigneeId) {

        return ResponseEntity.ok(
                issueService.getIssuesByAssigneeId(
                        assigneeId));
    }
}
