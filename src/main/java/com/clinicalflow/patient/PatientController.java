package com.clinicalflow.patient;

import com.clinicalflow.common.ApiResponse;
import com.clinicalflow.patient.dto.PatientRequest;
import com.clinicalflow.patient.dto.PatientResponse;
import com.clinicalflow.patient.dto.PatientUpdateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/patients")
@PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiResponse<PatientResponse>> registerPatient(
            @Valid @RequestBody PatientRequest request) {

        PatientResponse response = patientService.registerPatient(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Patient registered successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PatientResponse>>> getAllPatients() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patients retrieved successfully",
                        patientService.getAllPatients()
                ));
    }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> getPatientById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient retrieved successfully",
                        patientService.getPatientById(id)
                ));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> updatePatient(
            @PathVariable UUID id,
            @Valid @RequestBody PatientUpdateRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient updated successfully",
                        patientService.updatePatient(id, request)
                )
        );
    }
}