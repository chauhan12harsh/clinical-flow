package com.clinicalflow.medication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class MedicationResponse {

    private UUID id;
    private String medicationName;
    private String description;
    private String strength;
    private String form;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}