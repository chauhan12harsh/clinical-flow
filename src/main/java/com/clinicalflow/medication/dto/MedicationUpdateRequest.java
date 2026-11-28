package com.clinicalflow.medication.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicationUpdateRequest {

    private String medicationName;

    private String description;

    private String strength;

    private String form;
}