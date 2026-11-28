package com.clinicalflow.doctor.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class DoctorResponse {

    private UUID id;
    private String doctorCode;
    private String firstName;
    private String lastName;
    private String specialization;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}