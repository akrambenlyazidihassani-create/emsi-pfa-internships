package com.emsi.pfa.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/internships")
public class InternshipController {

    @GetMapping("/milestones")
    public List<Map<String, String>> milestones() {
        return List.of(
            Map.of("phase", "Kickoff", "status", "COMPLETED"),
            Map.of("phase", "Tutor Assignment", "status", "COMPLETED"),
            Map.of("phase", "Report Submission", "status", "IN_PROGRESS")
        );
    }
}
