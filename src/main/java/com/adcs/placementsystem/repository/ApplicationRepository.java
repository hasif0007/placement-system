package com.adcs.placementsystem.repository;

import com.adcs.placementsystem.model.Application;
import com.adcs.placementsystem.model.Job;
import com.adcs.placementsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByUser(User user);
    List<Application> findByJob(Job job);
    boolean existsByUserAndJob(User user, Job job);
}
