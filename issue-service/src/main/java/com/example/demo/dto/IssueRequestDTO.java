package com.example.demo.dto;

import com.example.demo.entity.IssueType;
import com.example.demo.entity.Priority;
import com.example.demo.entity.Status;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class IssueRequestDTO {

    @NotNull(message = "Assignee is required")
    @Positive(message = "Assignee must be a positive number")
    private Integer assignee;


    @NotNull(message = "Project ID is required")
    @Positive(message = "Project ID must be a positive number")
    private Integer projectId;

    @NotBlank(message = "Description is required")
    @Size(max = 2000, message = "Description cannot exceed 2000 characters")
    private String description;

    @NotBlank(message = "Summary is required")
    @Size(max = 255, message = "Summary cannot exceed 255 characters")
    private String summary;

    @NotNull(message = "Priority is required")
    private Priority priority;

    @NotNull(message = "Status is required")
    private Status status;

    @NotNull(message = "Created-by user is required")
    @Positive(message = "Created-by user must be a positive number")
    private Integer createdBy;

    @Size(max = 100, message = "Sprint cannot exceed 100 characters")
    private String sprint;

    @PositiveOrZero(message = "Story point cannot be negative")
    private Integer storyPoint;

    @Size(max = 500, message = "Tags cannot exceed 500 characters")
    private String tags;

    @NotNull(message = "Issue type is required")
    private IssueType type;

    public IssueRequestDTO() {
    }

    public Integer getAssignee() {
        return assignee;
    }

    public void setAssignee(Integer assignee) {
        this.assignee = assignee;
    }

 
    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Integer getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Integer createdBy) {
        this.createdBy = createdBy;
    }

    public String getSprint() {
        return sprint;
    }

    public void setSprint(String sprint) {
        this.sprint = sprint;
    }

    public Integer getStoryPoint() {
        return storyPoint;
    }

    public void setStoryPoint(Integer storyPoint) {
        this.storyPoint = storyPoint;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public IssueType getType() {
        return type;
    }

    public void setType(IssueType type) {
        this.type = type;
    }
}
