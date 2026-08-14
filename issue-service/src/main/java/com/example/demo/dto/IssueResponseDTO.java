package com.example.demo.dto;

import java.time.LocalDateTime;



import com.example.demo.entity.IssueType;
import com.example.demo.entity.Priority;
import com.example.demo.entity.Status;

public class IssueResponseDTO {

    private Integer id;
    private Integer assignee;

private LocalDateTime createdOn;
private LocalDateTime lastUpdated;
    private Integer projectId;
    private String description;
    private String summary;
    private Priority priority;
    private Status status;
    private Integer createdBy;
    private String sprint;
    private Integer storyPoint;
    private String tags;
    private IssueType type;

    public IssueResponseDTO() {
    }

    public IssueResponseDTO(
            Integer id,
            Integer assignee,
            LocalDateTime createdOn,
            LocalDateTime lastUpdated,
            Integer projectId,
            String description,
            String summary,
            Priority priority,
            Status status,
            Integer createdBy,
            String sprint,
            Integer storyPoint,
            String tags,
            IssueType type) {

        this.id = id;
        this.assignee = assignee;
        this.createdOn = createdOn;
        this.lastUpdated = lastUpdated;
        this.projectId = projectId;
        this.description = description;
        this.summary = summary;
        this.priority = priority;
        this.status = status;
        this.createdBy = createdBy;
        this.sprint = sprint;
        this.storyPoint = storyPoint;
        this.tags = tags;
        this.type = type;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAssignee() {
        return assignee;
    }

    public void setAssignee(Integer assignee) {
        this.assignee = assignee;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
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
