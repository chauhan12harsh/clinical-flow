package com.clinicalflow.medication.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicationRequest {

    @NotBlank(message = "Medication name is required")
    private String medicationName;

    private String description;

    @NotBlank(message = "Medication strength is required")
    private String strength;

    @NotBlank(message = "Medication form is required")
    private String form;
}