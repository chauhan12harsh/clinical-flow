package com.clinicalflow.medication;

import com.clinicalflow.common.ApiResponse;
import com.clinicalflow.medication.dto.MedicationRequest;
import com.clinicalflow.medication.dto.MedicationResponse;
import com.clinicalflow.medication.dto.MedicationUpdateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/medications")
@RequiredArgsConstructor
public class MedicationController {

    private final MedicationService medicationService;

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ApiResponse<MedicationResponse>> createMedication(
            @Valid @RequestBody MedicationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Medication created successfully",
                        medicationService.createMedication(request)
                ));
    }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<MedicationResponse>>> getAllMedications() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Medications retrieved successfully",
                        medicationService.getAllMedications()
                )
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MedicationResponse>> getMedicationById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Medication retrieved successfully",
                        medicationService.getMedicationById(id)
                )
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<MedicationResponse>> updateMedication(
            @PathVariable UUID id,
            @Valid @RequestBody MedicationUpdateRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Medication updated successfully",
                        medicationService.updateMedication(id, request)
                )
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<MedicationResponse>>> searchMedications(
            @RequestParam String name) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Medications retrieved successfully",
                        medicationService.searchMedications(name)
                )
        );
    }
}