package com.portfolio.dto;

import com.portfolio.entity.Project;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProjectDTO {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private List<String> technologies;
    private String githubLink;
    private String liveLink;
    private String image;
    private boolean featured;
    private Project.ProjectStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
