package com.kordzo.ats.applications;

import jakarta.persistence.*;

@Entity
@Table(name = "cover_letters")
public class CoverLetter {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long coverLetterId;
    private String link;
    private String comment;
}
