
package com.clinicalflow.encounter;

import com.clinicalflow.common.ApiResponse;
import com.clinicalflow.encounter.dto.EncounterRequest;
import com.clinicalflow.encounter.dto.EncounterResponse;
import com.clinicalflow.encounter.dto.EncounterUpdateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/encounters")
@PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')")
@RequiredArgsConstructor
public class EncounterController {

    private final EncounterService encounterService;

    @PostMapping
    public ResponseEntity<ApiResponse<EncounterResponse>> createEncounter(
            @Valid @RequestBody EncounterRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Encounter created successfully",
                        encounterService.createEncounter(request)
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EncounterResponse>>> getAllEncounters() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Encounters retrieved successfully",
                        encounterService.getAllEncounters()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EncounterResponse>> getEncounterById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Encounter retrieved successfully",
                        encounterService.getEncounterById(id)
                )
        );
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponse<List<EncounterResponse>>> getEncountersByPatient(
            @PathVariable UUID patientId) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient encounters retrieved successfully",
                        encounterService.getEncountersByPatient(patientId)
                )
        );
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<ApiResponse<List<EncounterResponse>>> getEncountersByDoctor(
            @PathVariable UUID doctorId) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Doctor encounters retrieved successfully",
                        encounterService.getEncountersByDoctor(doctorId)
                )
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<EncounterResponse>> updateEncounter(
            @PathVariable UUID id,
            @Valid @RequestBody EncounterUpdateRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Encounter updated successfully",
                        encounterService.updateEncounter(id, request)
                )
        );
    }

    @PatchMapping("/{id}/status/{status}")
    public ResponseEntity<ApiResponse<String>> updateEncounter(
            @PathVariable UUID id,
            @PathVariable EncounterStatus status
            ) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Encounter Marked " + status,
                        encounterService.updateEncounterStatus(id,status)
                )
        );
    }
}
