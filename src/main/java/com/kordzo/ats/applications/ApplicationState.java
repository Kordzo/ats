package com.kordzo.ats.applications;

public enum ApplicationState {
    IK_HEB_GESOLLICITEERD("ik heb gesolliciteerd"),
    IK_HEB_NIET_GESOLLICITEERD("ik heb niet gesolliciteerd"),
    GEEN_REACTIE("ik heb nog geen reactie van de werkgever gekregen"),
    UITGENODIGD("ik ben uitgenodigd voor een sollicitatiegesprek"),
    GEWEEST_NAAR_GESPREK("ik ben op sollicitatiegesprek geweest"),
    AANGEWORVEN("ik ben aangeworven"),
    NIET_AANGEWORVEN("ik ben niet aangeworven"),
    ANDERE("andere");

    private final String label;

    ApplicationState(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
