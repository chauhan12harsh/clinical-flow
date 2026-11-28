package com.clinicalflow.medication;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MedicationRepository extends JpaRepository<Medication, UUID> {

    boolean existsByMedicationNameIgnoreCaseAndStrengthIgnoreCaseAndFormIgnoreCase(
            String medicationName,
            String strength,
            String form
    );

    List<Medication> findByMedicationNameStartingWithIgnoreCase(String name);

}
