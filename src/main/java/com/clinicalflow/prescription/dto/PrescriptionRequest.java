package com.clinicalflow.prescription.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class PrescriptionRequest {

    @NotNull(message = "Encounter ID is required")
    private UUID encounterId;

    private String notes;

    @NotEmpty(message = "At least one medication is required")
    @Valid
    private List<PrescriptionItemRequest> items;
}