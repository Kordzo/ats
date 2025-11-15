package com.kordzo.ats.applications;

import jakarta.persistence.*;

@Entity
@Table(name = "curriculum_vitaes")
public class CurriculumVitae {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long curriculumVitaeId;
    private String link;
    private String comment;
}
