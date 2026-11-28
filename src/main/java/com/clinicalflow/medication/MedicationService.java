package com.clinicalflow.medication;

import com.clinicalflow.exception.ResourceNotFoundException;
import com.clinicalflow.medication.dto.MedicationRequest;
import com.clinicalflow.medication.dto.MedicationResponse;
import com.clinicalflow.medication.dto.MedicationUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MedicationService {

    private final MedicationRepository medicationRepository;

    @Transactional
    public MedicationResponse createMedication(MedicationRequest request) {

        if (medicationRepository
                .existsByMedicationNameIgnoreCaseAndStrengthIgnoreCaseAndFormIgnoreCase(
                        request.getMedicationName(),
                        request.getStrength(),
                        request.getForm())) {

            throw new IllegalArgumentException(
                    "This medication already exists with the same strength and form"
            );
        }

        Medication medication = new Medication();

        medication.setMedicationName(request.getMedicationName());
        medication.setDescription(request.getDescription());
        medication.setStrength(request.getStrength());
        medication.setForm(request.getForm());

        return mapToResponse(medicationRepository.save(medication));
    }

    @Transactional(readOnly = true)
    public List<MedicationResponse> getAllMedications() {
        return medicationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public MedicationResponse getMedicationById(UUID id) {
        return mapToResponse(findMedication(id));
    }

    @Transactional
    public MedicationResponse updateMedication(
            UUID id,
            MedicationUpdateRequest request) {

        if (medicationRepository
                .existsByMedicationNameIgnoreCaseAndStrengthIgnoreCaseAndFormIgnoreCase(
                        request.getMedicationName(),
                        request.getStrength(),
                        request.getForm())) {

            throw new IllegalArgumentException(
                    "This medication already exists with the same strength and form"
            );
        }

        Medication medication = findMedication(id);

        if (request.getMedicationName() != null) {
            medication.setMedicationName(request.getMedicationName());
        }

        if (request.getDescription() != null) {
            medication.setDescription(request.getDescription());
        }

        if (request.getStrength() != null) {
            medication.setStrength(request.getStrength());
        }

        if (request.getForm() != null) {
            medication.setForm(request.getForm());
        }

        return mapToResponse(medicationRepository.save(medication));
    }

    private Medication findMedication(UUID id) {
        return medicationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Medication not found with id: " + id
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<MedicationResponse> searchMedications(String name) {

        List<MedicationResponse> medications = medicationRepository
                .findByMedicationNameStartingWithIgnoreCase(name)
                .stream()
                .map(this::mapToResponse)
                .toList();

        if (medications.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No medications found matching: " + name
            );
        }

        return medications;
    }

    private MedicationResponse mapToResponse(Medication medication) {
        return new MedicationResponse(
                medication.getId(),
                medication.getMedicationName(),
                medication.getDescription(),
                medication.getStrength(),
                medication.getForm(),
                medication.getCreatedAt(),
                medication.getUpdatedAt()
        );
    }
}