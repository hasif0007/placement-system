package com.adcs.placementsystem.controller;

import com.adcs.placementsystem.model.Job;
import com.adcs.placementsystem.model.User;
import com.adcs.placementsystem.security.CustomUserDetails;
import com.adcs.placementsystem.service.ApplicationService;
import com.adcs.placementsystem.service.FileStorageService;
import com.adcs.placementsystem.service.JobService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/student")
public class StudentController {
    private final JobService jobService;
    private final ApplicationService applicationService;
    private final FileStorageService fileStorageService;

    public StudentController(JobService jobService, ApplicationService applicationService, FileStorageService fileStorageService) {
        this.jobService = jobService;
        this.applicationService = applicationService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User user = userDetails.getUser();
        model.addAttribute("applications", applicationService.getApplicationsByUser(user));
        return "student/dashboard";
    }

    @GetMapping("/jobs")
    public String jobListings(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Job> jobs = jobService.findAllJobs();
        if (keyword != null && !keyword.isEmpty()) {
            jobs = jobs.stream()
                .filter(j -> j.getTitle().toLowerCase().contains(keyword.toLowerCase()) || 
                             j.getCompany().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
        }
        model.addAttribute("jobs", jobs);
        model.addAttribute("keyword", keyword);
        return "student/job-listings";
    }

    @GetMapping("/jobs/apply/{id}")
    public String showApplyForm(@PathVariable("id") Long id, Model model) {
        Job job = jobService.findJobById(id).orElseThrow(() -> new IllegalArgumentException("Invalid job id"));
        model.addAttribute("job", job);
        return "student/apply-form";
    }

    @PostMapping("/jobs/apply/{id}")
    public String applyForJob(@PathVariable("id") Long id,
                              @RequestParam("resume") MultipartFile resume,
                              @AuthenticationPrincipal CustomUserDetails userDetails,
                              Model model) {
        Job job = jobService.findJobById(id).orElseThrow(() -> new IllegalArgumentException("Invalid job id"));
        User user = userDetails.getUser();
        
        try {
            String fileName = fileStorageService.storeFile(resume);
            applicationService.applyForJob(user, job, fileName);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("job", job);
            return "student/apply-form";
        }
        return "redirect:/student/dashboard?applied";
    }
}
