package com.clinicalflow.prescription.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class PrescriptionResponse {

    private UUID id;
    private String prescriptionCode;

    private UUID encounterId;
    private String encounterCode;

    private String notes;
    private List<PrescriptionItemResponse> items;

    private LocalDateTime createdAt;
}