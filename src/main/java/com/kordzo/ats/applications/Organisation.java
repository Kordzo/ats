package com.kordzo.ats.applications;

import jakarta.persistence.*;

@Entity
@Table(name = "organisations")
public class Organisation {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long organisationId;
    private String name;
    private String street;
    private String building;
    @ManyToOne (optional = false, fetch = FetchType.LAZY)
    private Location location;
}
