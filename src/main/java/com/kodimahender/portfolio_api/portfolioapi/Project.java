package com.kodimahender.portfolio_api.portfolioapi;

import jakarta.persistence.*;
import lombok.Data;

@Entity // Tells JPA this is a table
@Data
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    @Column(length = 1000) // Allow for longer descriptions
    private String description;
    private String imageUrl;
    private String githubUrl;
    private String liveDemoUrl;

    // Getters and Setters... (You can ask VS Code to auto-generate these)
}