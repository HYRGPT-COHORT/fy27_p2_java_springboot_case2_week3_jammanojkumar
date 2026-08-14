package com.example.demo.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.IssueDTO;

@FeignClient(name = "issue-service")
public interface IssueClient {

    @GetMapping("/api/issues/project/{projectId}")
    List<IssueDTO> getIssuesByProject(
            @PathVariable("projectId") Integer projectId);
    
  
}
