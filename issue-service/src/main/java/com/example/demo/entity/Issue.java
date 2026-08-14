package com.example.demo.entity;

import java.time.LocalDateTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "issue")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Integer assignee;

	@Column(name = "created_on", nullable = false)
	private LocalDateTime createdOn;
	
	@Column(name = "last_updated", nullable = false)
	private LocalDateTime lastUpdated;
	
    @Column(name = "project_id", nullable = false)
    private Integer projectId;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String summary;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(name = "created_by", nullable = false)
    private Integer createdBy;

    private String sprint;

    @Column(name = "story_point")
    private Integer storyPoint;

    private String tags;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueType type;

    public Issue() {
    }

    public Issue(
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
