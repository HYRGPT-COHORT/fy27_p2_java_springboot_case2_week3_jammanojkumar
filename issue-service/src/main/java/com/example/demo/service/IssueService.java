package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.IssueRequestDTO;
import com.example.demo.dto.IssueResponseDTO;

public interface IssueService {

    IssueResponseDTO createIssue(IssueRequestDTO request);

    List<IssueResponseDTO> getAllIssues();

    IssueResponseDTO getIssueById(Integer id);

    IssueResponseDTO updateIssue(
            Integer id,
            IssueRequestDTO request);

    void deleteIssue(Integer id);

    List<IssueResponseDTO> getIssuesByProjectId(
            Integer projectId);

    List<IssueResponseDTO> getIssuesByOwnerId(
            Integer ownerId);

    List<IssueResponseDTO> getIssuesByAssigneeId(
            Integer assigneeId);
}
