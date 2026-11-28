package com.clinicalflow.prescription;

import com.clinicalflow.common.ApiResponse;
import com.clinicalflow.prescription.dto.PrescriptionRequest;
import com.clinicalflow.prescription.dto.PrescriptionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/prescriptions")
@PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @PostMapping
    public ResponseEntity<ApiResponse<PrescriptionResponse>> createPrescription(
            @Valid @RequestBody PrescriptionRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Prescription created successfully",
                        prescriptionService.createPrescription(request)
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PrescriptionResponse>>> getAllPrescriptions() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Prescriptions retrieved successfully",
                        prescriptionService.getAllPrescriptions()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PrescriptionResponse>> getPrescriptionById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Prescription retrieved successfully",
                        prescriptionService.getPrescriptionById(id)
                )
        );
    }

    @GetMapping("/encounter/{encounterId}")
    public ResponseEntity<ApiResponse<List<PrescriptionResponse>>> getPrescriptionsByEncounter(
            @PathVariable UUID encounterId) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Prescriptions retrieved successfully",
                        prescriptionService.getPrescriptionsByEncounter(encounterId)
                )
        );
    }
}