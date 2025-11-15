package com.kordzo.ats.applications;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "applications")
public class Application {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long applicationId;
    private String jobTitle;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Organisation organisation;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private CurriculumVitae curriculumVitae;
    @ManyToOne(optional = false,fetch = FetchType.LAZY)
    private CoverLetter coverLetter;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private ApplicationSource applicationSource;
    private LocalDate applicationDate;
    @Enumerated(EnumType.STRING)
    private ApplicationState applicationState;
    private String comment;
    private BigDecimal distance;
    @Enumerated(EnumType.STRING)
    private ApplicationStatus applicationStatus;


}
