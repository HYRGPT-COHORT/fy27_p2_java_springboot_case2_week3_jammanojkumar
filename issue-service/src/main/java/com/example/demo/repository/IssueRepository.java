package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Integer> {

    List<Issue> findByProjectId(Integer projectId);

    List<Issue> findByAssignee(Integer assignee);

    List<Issue> findByCreatedBy(Integer createdBy);
}
