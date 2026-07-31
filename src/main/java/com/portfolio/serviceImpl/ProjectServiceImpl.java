package com.portfolio.serviceImpl;

import com.portfolio.dto.ProjectDTO;
import com.portfolio.entity.Project;
import com.portfolio.exception.ResourceNotFoundException;
import com.portfolio.repository.ProjectRepository;
import com.portfolio.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    @Override
    public Page<ProjectDTO> getAllProjects(Pageable pageable, String search) {
        Page<Project> page = (search == null || search.isBlank())
                ? projectRepository.findAll(pageable)
                : projectRepository.findByTitleContainingIgnoreCase(search, pageable);
        return page.map(this::toDTO);
    }

    @Override
    public ProjectDTO getProjectById(Long id) {
        return toDTO(findEntity(id));
    }

    @Override
    @Transactional
    public ProjectDTO createProject(ProjectDTO dto) {
        Project project = toEntity(dto);
        return toDTO(projectRepository.save(project));
    }

    @Override
    @Transactional
    public ProjectDTO updateProject(Long id, ProjectDTO dto) {
        Project project = findEntity(id);
        project.setTitle(dto.getTitle());
        project.setDescription(dto.getDescription());
        project.setTechnologies(dto.getTechnologies());
        project.setGithubLink(dto.getGithubLink());
        project.setLiveLink(dto.getLiveLink());
        project.setImage(dto.getImage());
        project.setFeatured(dto.isFeatured());
        if (dto.getStatus() != null) {
            project.setStatus(dto.getStatus());
        }
        return toDTO(projectRepository.save(project));
    }

    @Override
    @Transactional
    public void deleteProject(Long id) {
        Project project = findEntity(id);
        projectRepository.delete(project);
    }

    private Project findEntity(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
    }

    private ProjectDTO toDTO(Project project) {
        ProjectDTO dto = new ProjectDTO();
        dto.setId(project.getId());
        dto.setTitle(project.getTitle());
        dto.setDescription(project.getDescription());
        dto.setTechnologies(project.getTechnologies());
        dto.setGithubLink(project.getGithubLink());
        dto.setLiveLink(project.getLiveLink());
        dto.setImage(project.getImage());
        dto.setFeatured(project.isFeatured());
        dto.setStatus(project.getStatus());
        dto.setCreatedAt(project.getCreatedAt());
        dto.setUpdatedAt(project.getUpdatedAt());
        return dto;
    }

    private Project toEntity(ProjectDTO dto) {
        Project project = new Project();
        project.setTitle(dto.getTitle());
        project.setDescription(dto.getDescription());
        project.setTechnologies(dto.getTechnologies());
        project.setGithubLink(dto.getGithubLink());
        project.setLiveLink(dto.getLiveLink());
        project.setImage(dto.getImage());
        project.setFeatured(dto.isFeatured());
        if (dto.getStatus() != null) {
            project.setStatus(dto.getStatus());
        }
        return project;
    }
}
