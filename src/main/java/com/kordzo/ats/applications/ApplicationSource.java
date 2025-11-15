package com.kordzo.ats.applications;

import jakarta.persistence.*;

@Entity
@Table(name = "application_sources")
public class ApplicationSource {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long applicationSourceId;
    private String name;
}
