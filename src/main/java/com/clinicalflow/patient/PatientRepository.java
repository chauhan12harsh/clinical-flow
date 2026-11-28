package com.clinicalflow.patient;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {

    Optional<Patient> findByPatientCode(String patientCode);

    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByEmail(String email);
}