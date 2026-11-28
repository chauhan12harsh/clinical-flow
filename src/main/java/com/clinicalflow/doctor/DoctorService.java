package com.clinicalflow.doctor;

import com.clinicalflow.doctor.dto.DoctorRequest;
import com.clinicalflow.doctor.dto.DoctorResponse;
import com.clinicalflow.doctor.dto.DoctorUpdateRequest;
import com.clinicalflow.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    @Transactional
    public DoctorResponse registerDoctor(DoctorRequest request) {

        if (doctorRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Doctor email already exists");
        }

        Doctor doctor = new Doctor();

        doctor.setDoctorCode(generateDoctorCode());
        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setEmail(request.getEmail());
        doctor.setPhoneNumber(request.getPhoneNumber());

        Doctor savedDoctor = doctorRepository.save(doctor);

        return mapToResponse(savedDoctor);
    }

    @Transactional(readOnly = true)
    public List<DoctorResponse> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public DoctorResponse getDoctorById(UUID id) {

        Doctor doctor = findDoctor(id);

        return mapToResponse(doctor);
    }

    @Transactional
    public DoctorResponse updateDoctor(UUID id, DoctorUpdateRequest request) {

        Doctor doctor = findDoctor(id);

        if (request.getFirstName() != null) {
            doctor.setFirstName(request.getFirstName());
        }

        if (request.getLastName() != null) {
            doctor.setLastName(request.getLastName());
        }

        if (request.getSpecialization() != null) {
            doctor.setSpecialization(request.getSpecialization());
        }

        return mapToResponse(doctorRepository.save(doctor));
    }

    private Doctor findDoctor(UUID id) {

        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found with ID: " + id
                        ));
    }

    private String generateDoctorCode() {
        return "DR-" + UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();
    }

    private DoctorResponse mapToResponse(Doctor doctor) {

        return new DoctorResponse(
                doctor.getId(),
                doctor.getDoctorCode(),
                doctor.getFirstName(),
                doctor.getLastName(),
                doctor.getSpecialization(),
                doctor.getCreatedAt(),
                doctor.getUpdatedAt()
        );
    }
}