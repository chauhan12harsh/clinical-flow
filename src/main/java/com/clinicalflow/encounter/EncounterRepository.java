package com.clinicalflow.encounter;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface EncounterRepository extends JpaRepository<Encounter, UUID> {

    List<Encounter> findByPatientId(UUID patientId);

    List<Encounter> findByDoctorId(UUID doctorId);
}