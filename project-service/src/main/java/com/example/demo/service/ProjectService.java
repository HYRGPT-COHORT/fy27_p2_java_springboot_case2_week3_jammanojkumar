package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.IssueDTO;
import com.example.demo.dto.ProjectRequestDTO;
import com.example.demo.dto.ProjectResponseDTO;

public interface ProjectService {

    ProjectResponseDTO createProject(ProjectRequestDTO request);

    List<ProjectResponseDTO> getAllProjects();

    ProjectResponseDTO getProjectById(Integer projectId);

    ProjectResponseDTO updateProject(
            Integer projectId,
            ProjectRequestDTO request);

    void deleteProject(Integer projectId);

    List<ProjectResponseDTO> getProjectsByOwner(Integer ownerId);

    List<IssueDTO> getIssuesByProject(Integer projectId);

    List<IssueDTO> getIssuesByProjectName(String projectName);
}
