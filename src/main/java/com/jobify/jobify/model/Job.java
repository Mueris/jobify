package com.jobify.jobify.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private String city;

    @Enumerated(EnumType.STRING)
    private JobType type; // FULL_TIME, PART_TIME, REMOTE, etc.

    private LocalDateTime createdAt = LocalDateTime.now();


    // RELATIONSHIPS

    // Many jobs belong to one employer (User)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employer_id")
    private User employer;

    // One job can have many applications
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Application> applications;


    // ENUM

    public enum JobType {
        FULL_TIME,
        PART_TIME,
        REMOTE,
        HYBRID,
        INTERNSHIP
    }
}
