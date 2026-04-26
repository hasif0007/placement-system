package com.adcs.placementsystem.service;

import com.adcs.placementsystem.model.Application;
import com.adcs.placementsystem.model.ApplicationStatus;
import com.adcs.placementsystem.model.Job;
import com.adcs.placementsystem.model.Role;
import com.adcs.placementsystem.model.User;
import com.adcs.placementsystem.repository.ApplicationRepository;
import com.adcs.placementsystem.repository.JobRepository;
import com.adcs.placementsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, JobRepository jobRepository, ApplicationRepository applicationRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (jobRepository.count() == 0) {
            System.out.println("Seeding Jobs...");
            List<Job> jobsToSeed = Arrays.asList(
                    createJob("Software Engineer", "TechCorp", "Develop scalable web applications.", "New York"),
                    createJob("Software Engineer", "Innova", "Backend API development.", "San Francisco"),
                    createJob("Software Engineer", "GlobalTech", "Full-stack development.", "London"),
                    createJob("Software Engineer", "NextGen", "Build cloud infrastructure.", "Tokyo"),
                    createJob("Data Scientist", "DataWorks", "Analyze large datasets.", "Boston"),
                    createJob("Product Manager", "Visionary", "Lead product development.", "Seattle"),
                    createJob("UX Designer", "CreativeMinds", "Design intuitive interfaces.", "Austin"),
                    createJob("DevOps Engineer", "CloudSys", "Manage CI/CD pipelines.", "Denver"),
                    createJob("Frontend Developer", "WebStudio", "React and Angular expert.", "Chicago"),
                    createJob("Backend Developer", "ServerPro", "Node.js and Java.", "Atlanta"),
                    createJob("Mobile Developer", "Appify", "iOS and Android apps.", "Miami"),
                    createJob("QA Engineer", "BugFree", "Automated testing.", "Dallas"),
                    createJob("System Analyst", "Enterprise Solutions", "Analyze system requirements.", "Houston"),
                    createJob("Database Admin", "DataVault", "Manage MySQL and PostgreSQL.", "Phoenix"),
                    createJob("Cloud Architect", "SkyHigh", "AWS and Azure architecture.", "San Diego"),
                    createJob("Security Analyst", "SecureNet", "Cybersecurity monitoring.", "Detroit"),
                    createJob("Network Engineer", "ConnectInc", "Network infrastructure.", "San Jose"),
                    createJob("IT Support", "HelpDesk", "Internal IT support.", "Portland"),
                    createJob("Scrum Master", "AgileOps", "Facilitate agile teams.", "Charlotte"),
                    createJob("Business Analyst", "BizIntel", "Business process optimization.", "Las Vegas")
            );
            jobRepository.saveAll(jobsToSeed);

            // Seed a student
            User student = new User();
            student.setUsername("student1");
            student.setEmail("student1@adcs.com");
            student.setPassword(passwordEncoder.encode("Student@123"));
            student.setRole(Role.ROLE_STUDENT);
            userRepository.save(student);

            // Seed 4 applications for Software Engineer in different cities
            System.out.println("Seeding Applications...");
            for (int i = 0; i < 4; i++) {
                Job job = jobsToSeed.get(i); // The first 4 are Software Engineer in NY, SF, London, Tokyo
                Application app = new Application();
                app.setUser(student);
                app.setJob(job);
                app.setResumeFilePath("sample_resume.pdf");
                app.setStatus(ApplicationStatus.PENDING);
                app.setAppliedDate(LocalDateTime.now());
                applicationRepository.save(app);
            }
        }
    }

    private Job createJob(String title, String company, String description, String location) {
        Job job = new Job();
        job.setTitle(title);
        job.setCompany(company);
        job.setDescription(description);
        job.setLocation(location);
        job.setPostedDate(LocalDateTime.now());
        return job;
    }
}
