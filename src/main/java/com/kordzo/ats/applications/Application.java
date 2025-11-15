package com.kordzo.ats.applications;

import jakarta.persistence.*;

@Entity
@Table(name = "applications")
public class Application {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long applicationId;
    private String jobTitle;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Organisation organisation;

}
