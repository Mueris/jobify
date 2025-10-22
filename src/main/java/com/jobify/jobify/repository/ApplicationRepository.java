package com.jobify.jobify.repository;

import com.jobify.jobify.model.Application;
import com.jobify.jobify.model.Job;
import com.jobify.jobify.model.User;
import com.jobify.jobify.model.Application.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    // Find all applications by applicant (user)
    List<Application> findByApplicant(User applicant);

    // Find all applications for a given job
    List<Application> findByJob(Job job);

    // Find applications by applicant and status (like pending)
    List<Application> findByApplicantAndStatus(User applicant, ApplicationStatus status);

    // Count how many people applied to a job
    long countByJob(Job job);
}
