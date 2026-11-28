package com.clinicalflow.doctor;

import com.clinicalflow.common.ApiResponse;
import com.clinicalflow.doctor.dto.DoctorRequest;
import com.clinicalflow.doctor.dto.DoctorResponse;
import com.clinicalflow.doctor.dto.DoctorUpdateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/doctors")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    public ResponseEntity<ApiResponse<DoctorResponse>> registerDoctor(
            @Valid @RequestBody DoctorRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Doctor registered successfully",
                        doctorService.registerDoctor(request)
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DoctorResponse>>> getAllDoctors() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Doctors retrieved successfully",
                        doctorService.getAllDoctors()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorResponse>> getDoctorById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Doctor retrieved successfully",
                        doctorService.getDoctorById(id)
                )
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorResponse>> updateDoctor(
            @PathVariable UUID id,
            @Valid @RequestBody DoctorUpdateRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Doctor updated successfully",
                        doctorService.updateDoctor(id, request)
                )
        );
    }
}