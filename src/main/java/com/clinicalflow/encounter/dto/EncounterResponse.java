
package com.clinicalflow.encounter.dto;

import com.clinicalflow.encounter.EncounterStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class EncounterResponse {

    private UUID id;
    private String encounterCode;

    private UUID patientId;
    private String patientCode;
    private String patientName;

    private UUID doctorId;
    private String doctorCode;
    private String doctorName;

    private LocalDateTime visitDate;
    private String reason;
    private String diagnosis;
    private EncounterStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
