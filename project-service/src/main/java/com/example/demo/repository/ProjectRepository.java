package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Project;

public interface ProjectRepository
        extends JpaRepository<Project, Integer> {

    List<Project> findByProjectOwner(Integer projectOwner);

    Optional<Project> findByProjectName(String projectName);
    
    boolean existsByProjectName(String projectName);

    boolean existsByProjectNameAndIdNot(
            String projectName,
            Integer id);
}
