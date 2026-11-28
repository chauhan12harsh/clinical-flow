package com.clinicalflow.prescription.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class PrescriptionItemResponse {

    private UUID id;

    private UUID medicationId;
    private String medicationName;
    private String strength;
    private String form;

    private String dosage;
    private String frequency;
    private String duration;
    private String instructions;
}