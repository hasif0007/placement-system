package com.adcs.placementsystem.controller;

import com.adcs.placementsystem.model.ApplicationStatus;
import com.adcs.placementsystem.model.Job;
import com.adcs.placementsystem.service.ApplicationService;
import com.adcs.placementsystem.service.JobService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final JobService jobService;
    private final ApplicationService applicationService;

    public AdminController(JobService jobService, ApplicationService applicationService) {
        this.jobService = jobService;
        this.applicationService = applicationService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("jobs", jobService.findAllJobs());
        return "admin/dashboard";
    }

    @GetMapping("/jobs/new")
    public String showJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "admin/job-form";
    }

    @PostMapping("/jobs/save")
    public String saveJob(@Valid @ModelAttribute("job") Job job, BindingResult result) {
        if (result.hasErrors()) {
            return "admin/job-form";
        }
        jobService.saveJob(job);
        return "redirect:/admin/dashboard?success";
    }

    @GetMapping("/jobs/edit/{id}")
    public String editJobForm(@PathVariable("id") Long id, Model model) {
        Job job = jobService.findJobById(id).orElseThrow(() -> new IllegalArgumentException("Invalid job id"));
        model.addAttribute("job", job);
        return "admin/job-form";
    }

    @GetMapping("/jobs/delete/{id}")
    public String deleteJob(@PathVariable("id") Long id) {
        jobService.deleteJob(id);
        return "redirect:/admin/dashboard?deleted";
    }

    @GetMapping("/applications")
    public String viewAllApplications(Model model) {
        model.addAttribute("applications", applicationService.getAllApplications());
        return "admin/applications";
    }

    @PostMapping("/applications/{id}/status")
    public String updateApplicationStatus(@PathVariable("id") Long id, @RequestParam("status") ApplicationStatus status) {
        applicationService.updateStatus(id, status);
        return "redirect:/admin/applications?updated";
    }
}
