package com.kodimahender.portfolio_api.portfolioapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects") // All URLs in this class will start with this
@CrossOrigin(origins = "http://localhost:4200") // IMPORTANT: Allows your Angular app to call the API
public class ProjectController {

    @Autowired
    private ProjectRepository projectRepository;

    @GetMapping
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
}
