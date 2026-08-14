package com.example.demo.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.IssueRequestDTO;
import com.example.demo.dto.IssueResponseDTO;
import com.example.demo.dto.ProjectDatesDTO;
import com.example.demo.dto.UserReferenceDTO;
import com.example.demo.entity.Issue;
import com.example.demo.exception.InvalidIssueDatesException;
import com.example.demo.exception.InvalidIssueException;
import com.example.demo.exception.IssueNotFoundException;
import com.example.demo.exception.ProjectNotFoundException;
import com.example.demo.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {

    private final IssueRepository issueRepository;
    private final RestTemplate restTemplate;

    public IssueServiceImpl(
            IssueRepository issueRepository,
            RestTemplate restTemplate) {

        this.issueRepository = issueRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public IssueResponseDTO createIssue(
            IssueRequestDTO request) {

        validateIssueRequest(request);
        validateIssueUsers(request);

        ProjectDatesDTO projectDates =
                getProjectDates(request.getProjectId());

        validateCurrentDateWithinProject(projectDates);

        Issue issue = new Issue();

        copyRequestToEntity(request, issue);

        LocalDateTime now = LocalDateTime.now();

        issue.setCreatedOn(now);
        issue.setLastUpdated(now);

        Issue savedIssue =
                issueRepository.save(issue);

        return mapToResponse(savedIssue);
    }

    @Override
    public List<IssueResponseDTO> getAllIssues() {

        return issueRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public IssueResponseDTO getIssueById(
            Integer id) {

        Issue issue = findIssueOrThrow(id);

        return mapToResponse(issue);
    }

    @Override
    public IssueResponseDTO updateIssue(
            Integer id,
            IssueRequestDTO request) {

        Issue existingIssue =
                findIssueOrThrow(id);

        validateIssueRequest(request);
        validateIssueUsers(request);

        ProjectDatesDTO projectDates =
                getProjectDates(request.getProjectId());

        validateCurrentDateWithinProject(projectDates);

        copyRequestToEntity(
                request,
                existingIssue);

        /*
         * createdOn is intentionally not changed.
         * Only lastUpdated changes during an update.
         */
        existingIssue.setLastUpdated(
                LocalDateTime.now());

        Issue updatedIssue =
                issueRepository.save(existingIssue);

        return mapToResponse(updatedIssue);
    }

    @Override
    public void deleteIssue(Integer id) {

        Issue existingIssue =
                findIssueOrThrow(id);

        issueRepository.delete(existingIssue);
    }

    @Override
    public List<IssueResponseDTO> getIssuesByProjectId(
            Integer projectId) {

        validatePositiveId(
                projectId,
                "Project ID");

        /*
         * Calling Project Service confirms that
         * the project exists.
         */
        getProjectDates(projectId);

        return issueRepository
                .findByProjectId(projectId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<IssueResponseDTO> getIssuesByOwnerId(
            Integer ownerId) {

        validatePositiveId(
                ownerId,
                "Owner ID");

        return issueRepository
                .findByCreatedBy(ownerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<IssueResponseDTO> getIssuesByAssigneeId(
            Integer assigneeId) {

        validatePositiveId(
                assigneeId,
                "Assignee ID");

        return issueRepository
                .findByAssignee(assigneeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private Issue findIssueOrThrow(
            Integer id) {

        validatePositiveId(
                id,
                "Issue ID");

        return issueRepository.findById(id)
                .orElseThrow(() ->
                        new IssueNotFoundException(
                                "Issue not found with id: "
                                        + id));
    }

    private void validateIssueRequest(
            IssueRequestDTO request) {

        if (request == null) {
            throw new InvalidIssueException(
                    "Issue request cannot be null");
        }

        validatePositiveId(
                request.getProjectId(),
                "Project ID");

        validatePositiveId(
                request.getAssignee(),
                "Assignee ID");

        validatePositiveId(
                request.getCreatedBy(),
                "Created-by user ID");
    }

    private void validatePositiveId(
            Integer value,
            String fieldName) {

        if (value == null || value <= 0) {
            throw new InvalidIssueException(
                    fieldName
                            + " must be a positive number");
        }
    }

    private ProjectDatesDTO getProjectDates(
            Integer projectId) {

        try {
            ProjectDatesDTO projectDates =
                    restTemplate.getForObject(
                            "http://project-service/api/projects/{projectId}",
                            ProjectDatesDTO.class,
                            projectId);

            if (projectDates == null
                    || projectDates.getStartDate() == null
                    || projectDates.getEndDate() == null) {

                throw new ProjectNotFoundException(
                        "Project dates not found for project id: "
                                + projectId);
            }

            return projectDates;

        } catch (HttpClientErrorException.NotFound ex) {

            throw new ProjectNotFoundException(
                    "Project not found with id: "
                            + projectId);
        }
    }

    private void validateCurrentDateWithinProject(
            ProjectDatesDTO projectDates) {

        LocalDate projectStart =
                projectDates.getStartDate();

        LocalDate projectEnd =
                projectDates.getEndDate();

        if (projectStart.isAfter(projectEnd)) {
            throw new InvalidIssueDatesException(
                    "Project start date cannot be after "
                            + "project end date");
        }

        LocalDate today = LocalDate.now();

        if (today.isBefore(projectStart)
                || today.isAfter(projectEnd)) {

            throw new InvalidIssueDatesException(
                    "The current date must be between "
                            + projectStart
                            + " and "
                            + projectEnd
                            + ", inclusive");
        }
    }

    private void validateIssueUsers(
            IssueRequestDTO request) {

        UserReferenceDTO creator =
                getUserOrThrow(
                        request.getCreatedBy(),
                        "Created-by user");

        if (!hasRole(creator, "PROJECT_OWNER")) {
            throw new InvalidIssueException(
                    "User with id "
                            + request.getCreatedBy()
                            + " is not authorized "
                            + "to create issues");
        }

        boolean ownerAssigningToSelf =
                request.getAssignee()
                        .equals(request.getCreatedBy());

        if (ownerAssigningToSelf) {
            return;
        }

        UserReferenceDTO assignee =
                getUserOrThrow(
                        request.getAssignee(),
                        "Assignee");

        if (!hasRole(assignee, "ASSIGNEE")) {
            throw new InvalidIssueException(
                    "User with id "
                            + request.getAssignee()
                            + " does not have "
                            + "the ASSIGNEE role");
        }
    }


    private UserReferenceDTO getUserOrThrow(
            Integer userId,
            String fieldName) {

        try {
            UserReferenceDTO user =
                    restTemplate.getForObject(
                            "http://user-service/api/users/{userId}",
                            UserReferenceDTO.class,
                            userId);

            if (user == null) {
                throw new InvalidIssueException(
                        fieldName
                                + " does not exist with id: "
                                + userId);
            }

            return user;

        } catch (HttpClientErrorException.NotFound ex) {
            throw new InvalidIssueException(
                    fieldName
                            + " does not exist with id: "
                            + userId);
        }
    }


    private boolean hasRole(
            UserReferenceDTO user,
            String expectedRole) {

        return user.getRole() != null
                && user.getRole()
                        .trim()
                        .equalsIgnoreCase(expectedRole);
    }

    private void copyRequestToEntity(
            IssueRequestDTO request,
            Issue issue) {

        issue.setAssignee(
                request.getAssignee());

        issue.setProjectId(
                request.getProjectId());

        issue.setDescription(
                request.getDescription());

        issue.setSummary(
                request.getSummary());

        issue.setPriority(
                request.getPriority());

        issue.setStatus(
                request.getStatus());

        issue.setCreatedBy(
                request.getCreatedBy());

        issue.setSprint(
                request.getSprint());

        issue.setStoryPoint(
                request.getStoryPoint());

        issue.setTags(
                request.getTags());

        issue.setType(
                request.getType());
    }

    private IssueResponseDTO mapToResponse(
            Issue issue) {

        return new IssueResponseDTO(
                issue.getId(),
                issue.getAssignee(),
                issue.getCreatedOn(),
                issue.getLastUpdated(),
                issue.getProjectId(),
                issue.getDescription(),
                issue.getSummary(),
                issue.getPriority(),
                issue.getStatus(),
                issue.getCreatedBy(),
                issue.getSprint(),
                issue.getStoryPoint(),
                issue.getTags(),
                issue.getType());
    }
}
