package com.jobify.jobify.repository;

import com.jobify.jobify.model.Job;
import com.jobify.jobify.model.User;
import com.jobify.jobify.model.Job.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    // Find all jobs posted by a specific employer
    List<Job> findByEmployer(User employer);

    // Find jobs by city 
    List<Job> findByCityIgnoreCase(String city);

    // Find jobs by type (REMOTE, FULL_TIME)
    List<Job> findByType(JobType type);

    // Find jobs by title containing keyword
    List<Job> findByTitleContainingIgnoreCase(String keyword);
}
