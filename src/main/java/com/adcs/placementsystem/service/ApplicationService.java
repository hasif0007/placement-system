package com.adcs.placementsystem.service;

import com.adcs.placementsystem.model.Application;
import com.adcs.placementsystem.model.ApplicationStatus;
import com.adcs.placementsystem.model.Job;
import com.adcs.placementsystem.model.User;
import com.adcs.placementsystem.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public Application applyForJob(User user, Job job, String resumeFilePath) {
        if (applicationRepository.existsByUserAndJob(user, job)) {
            throw new RuntimeException("You have already applied for this job.");
        }
        Application application = new Application();
        application.setUser(user);
        application.setJob(job);
        application.setResumeFilePath(resumeFilePath);
        application.setStatus(ApplicationStatus.PENDING);
        return applicationRepository.save(application);
    }

    public List<Application> getApplicationsByUser(User user) {
        return applicationRepository.findByUser(user);
    }
    
    public List<Application> getApplicationsByJob(Job job) {
        return applicationRepository.findByJob(job);
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Optional<Application> findById(Long id) {
        return applicationRepository.findById(id);
    }

    public Application updateStatus(Long id, ApplicationStatus status) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        return applicationRepository.save(application);
    }
}
