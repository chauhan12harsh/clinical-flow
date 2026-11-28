
package com.clinicalflow.encounter.dto;

import com.clinicalflow.encounter.EncounterStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class EncounterUpdateRequest {

    @NotBlank
    private LocalDateTime visitDate;

    @NotBlank
    private String reason;

    @NotBlank
    private String diagnosis;

}
