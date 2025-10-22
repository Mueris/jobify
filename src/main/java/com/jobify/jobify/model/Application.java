package com.jobify.jobify.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime appliedAt = LocalDateTime.now();

    @Column(length = 1000)
    private String coverLetter;

    // RELATIONSHIPS

    // Each application is made by one user (applicant)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "applicant_id")
    private User applicant;

    // Each application belongs to one job
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id")
    private Job job;

    // -----------------------

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status = ApplicationStatus.PENDING; //Default Value

    public enum ApplicationStatus {
        PENDING, ACCEPTED, REJECTED
    }
}
