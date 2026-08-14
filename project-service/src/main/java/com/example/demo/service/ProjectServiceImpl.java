package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.example.demo.client.IssueClient;
import com.example.demo.dto.IssueDTO;
import com.example.demo.dto.ProjectRequestDTO;
import com.example.demo.dto.ProjectResponseDTO;
import com.example.demo.dto.UserOwnerResponseDTO;
import com.example.demo.entity.Project;
import com.example.demo.exception.DuplicateProjectException;
import com.example.demo.exception.InvalidProjectDatesException;
import com.example.demo.exception.InvalidProjectException;
import com.example.demo.exception.InvalidProjectOwnerException;
import com.example.demo.exception.ProjectNotFoundException;
import com.example.demo.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final IssueClient issueClient;
    private final RestTemplate restTemplate;

    public ProjectServiceImpl(
            ProjectRepository projectRepository,
            IssueClient issueClient,
            RestTemplate restTemplate) {

        this.projectRepository = projectRepository;
        this.issueClient = issueClient;
        this.restTemplate = restTemplate;
    }

    @Override
    public ProjectResponseDTO createProject(
            ProjectRequestDTO request) {

        validateProjectRequest(request);

        String projectName =
                normalizeProjectName(request.getProjectName());

        if (projectRepository.existsByProjectName(projectName)) {
            throw new DuplicateProjectException(
                    "Project already exists with name: "
                            + projectName);
        }

        Project project = new Project();

        copyRequestToEntity(request, project);

        Project savedProject =
                projectRepository.save(project);

        return mapToResponse(savedProject);
    }

    @Override
    public List<ProjectResponseDTO> getAllProjects() {

        return projectRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProjectResponseDTO getProjectById(
            Integer projectId) {

        Project project =
                findProjectOrThrow(projectId);

        return mapToResponse(project);
    }

    @Override
    public ProjectResponseDTO updateProject(
            Integer projectId,
            ProjectRequestDTO request) {

        validateProjectId(projectId);
        validateProjectRequest(request);

        Project project =
                findProjectOrThrow(projectId);

        String projectName =
                normalizeProjectName(request.getProjectName());

        boolean duplicateExists =
                projectRepository
                        .existsByProjectNameAndIdNot(
                                projectName,
                                projectId);

        if (duplicateExists) {
            throw new DuplicateProjectException(
                    "Another project already exists with name: "
                            + projectName);
        }

        copyRequestToEntity(request, project);

        Project updatedProject =
                projectRepository.save(project);

        return mapToResponse(updatedProject);
    }

    @Override
    public void deleteProject(Integer projectId) {

        Project project =
                findProjectOrThrow(projectId);

        projectRepository.delete(project);
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByOwner(
            Integer ownerId) {

        validateProjectOwner(ownerId);

        return projectRepository
                .findByProjectOwner(ownerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<IssueDTO> getIssuesByProject(
            Integer projectId) {

        findProjectOrThrow(projectId);

        return issueClient.getIssuesByProject(projectId);
    }

    @Override
    public List<IssueDTO> getIssuesByProjectName(
            String projectName) {

        String normalizedName =
                normalizeProjectName(projectName);

        Project project =
                projectRepository
                        .findByProjectName(normalizedName)
                        .orElseThrow(() ->
                                new ProjectNotFoundException(
                                        "Project not found with name: "
                                                + normalizedName));

        return issueClient.getIssuesByProject(
                project.getId());
    }

    private Project findProjectOrThrow(
            Integer projectId) {

        validateProjectId(projectId);

        return projectRepository
                .findById(projectId)
                .orElseThrow(() ->
                        new ProjectNotFoundException(
                                "Project not found with id: "
                                        + projectId));
    }

    private void validateProjectRequest(
            ProjectRequestDTO request) {

        if (request == null) {
            throw new InvalidProjectException(
                    "Project request cannot be null");
        }

        normalizeProjectName(
                request.getProjectName());

        validateProjectDates(request);

        validateProjectOwner(
                request.getProjectOwner());
    }

    private String normalizeProjectName(
            String projectName) {

        if (projectName == null
                || projectName.trim().isEmpty()) {

            throw new InvalidProjectException(
                    "Project name is required");
        }

        return projectName.trim();
    }

    private void validateProjectId(
            Integer projectId) {

        if (projectId == null
                || projectId <= 0) {

            throw new InvalidProjectException(
                    "Project ID must be a positive number");
        }
    }

    private void validateProjectDates(
            ProjectRequestDTO request) {

        LocalDate startDate =
                request.getStartDate();

        LocalDate endDate =
                request.getEndDate();

        if (startDate == null
                || endDate == null) {

            throw new InvalidProjectDatesException(
                    "Start date and end date are required");
        }

        if (!startDate.isBefore(endDate)) {
            throw new InvalidProjectDatesException(
                    "Start date must be before end date");
        }
    }

    private void validateProjectOwner(
            Integer ownerId) {

        if (ownerId == null
                || ownerId <= 0) {

            throw new InvalidProjectOwnerException(
                    "Project owner ID must be a positive number");
        }

        try {
            UserOwnerResponseDTO user =
                    restTemplate.getForObject(
                            "http://user-service/api/users/{userId}",
                            UserOwnerResponseDTO.class,
                            ownerId);

            if (user == null) {
                throw new InvalidProjectOwnerException(
                        "No user exists with ID: "
                                + ownerId);
            }

            if (!isProjectOwner(user.getRole())) {
                throw new InvalidProjectOwnerException(
                        "User with ID "
                                + ownerId
                                + " is not a project owner");
            }

        } catch (HttpClientErrorException ex) {

            if (ex.getStatusCode().value() == 404) {
                throw new InvalidProjectOwnerException(
                        "No user exists with ID: "
                                + ownerId);
            }

            throw ex;
        }
    }

    private boolean isProjectOwner(
            String role) {

        return role != null
                && role.trim()
                        .equalsIgnoreCase(
                                "PROJECT_OWNER");
    }

    private void copyRequestToEntity(
            ProjectRequestDTO request,
            Project project) {

        project.setProjectName(
                normalizeProjectName(
                        request.getProjectName()));

        project.setProjectOwner(
                request.getProjectOwner());

        project.setStartDate(
                request.getStartDate());

        project.setEndDate(
                request.getEndDate());
    }

    private ProjectResponseDTO mapToResponse(
            Project project) {

        return new ProjectResponseDTO(
                project.getId(),
                project.getProjectName(),
                project.getProjectOwner(),
                project.getStartDate(),
                project.getEndDate());
    }
}
