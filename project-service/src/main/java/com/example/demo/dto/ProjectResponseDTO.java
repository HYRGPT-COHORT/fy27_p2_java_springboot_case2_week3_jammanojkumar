package com.example.demo.dto;

import java.time.LocalDate;

public class ProjectResponseDTO {

    private Integer id;
    private String projectName;
    private Integer projectOwner;
    private LocalDate startDate;
    private LocalDate endDate;

    public ProjectResponseDTO() {
    }

    public ProjectResponseDTO(
            Integer id,
            String projectName,
            Integer projectOwner,
            LocalDate startDate,
            LocalDate endDate) {

        this.id = id;
        this.projectName = projectName;
        this.projectOwner = projectOwner;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Integer getId() {
        return id;
    }

    public String getProjectName() {
        return projectName;
    }

    public Integer getProjectOwner() {
        return projectOwner;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
}
