package com.portfolio.service;

import com.portfolio.dto.ProjectDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProjectService {
    Page<ProjectDTO> getAllProjects(Pageable pageable, String search);
    ProjectDTO getProjectById(Long id);
    ProjectDTO createProject(ProjectDTO dto);
    ProjectDTO updateProject(Long id, ProjectDTO dto);
    void deleteProject(Long id);
}
