package com.clinicalflow.prescription;

import com.clinicalflow.encounter.Encounter;
import com.clinicalflow.encounter.EncounterRepository;
import com.clinicalflow.exception.ResourceNotFoundException;
import com.clinicalflow.medication.Medication;
import com.clinicalflow.medication.MedicationRepository;
import com.clinicalflow.prescription.dto.PrescriptionItemRequest;
import com.clinicalflow.prescription.dto.PrescriptionItemResponse;
import com.clinicalflow.prescription.dto.PrescriptionRequest;
import com.clinicalflow.prescription.dto.PrescriptionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionItemRepository prescriptionItemRepository;
    private final EncounterRepository encounterRepository;
    private final MedicationRepository medicationRepository;

    @Transactional
    public PrescriptionResponse createPrescription(PrescriptionRequest request) {

        Encounter encounter = encounterRepository.findById(request.getEncounterId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Encounter not found with id: " + request.getEncounterId()
                ));

        Prescription prescription = new Prescription();
        prescription.setPrescriptionCode(
                "PRE-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase()
        );
        prescription.setEncounter(encounter);
        prescription.setNotes(request.getNotes());

        prescriptionRepository.save(prescription);

        for (PrescriptionItemRequest itemRequest : request.getItems()) {

            Medication medication = medicationRepository.findById(itemRequest.getMedicationId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Medication not found with id: " + itemRequest.getMedicationId()
                    ));

            PrescriptionItem item = new PrescriptionItem();
            item.setPrescription(prescription);
            item.setMedication(medication);
            item.setDosage(itemRequest.getDosage());
            item.setFrequency(itemRequest.getFrequency());
            item.setDuration(itemRequest.getDuration());
            item.setInstructions(itemRequest.getInstructions());

            prescriptionItemRepository.save(item);
        }

        return mapToResponse(prescription);
    }

    @Transactional(readOnly = true)
    public List<PrescriptionResponse> getAllPrescriptions() {
        return prescriptionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public PrescriptionResponse getPrescriptionById(UUID id) {
        return mapToResponse(findPrescription(id));
    }

    @Transactional(readOnly = true)
    public List<PrescriptionResponse> getPrescriptionsByEncounter(UUID encounterId) {

        if (!encounterRepository.existsById(encounterId)) {
            throw new ResourceNotFoundException(
                    "Encounter not found with id: " + encounterId
            );
        }

        return prescriptionRepository.findByEncounter_Id(encounterId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private Prescription findPrescription(UUID id) {
        return prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Prescription not found with id: " + id
                ));
    }

    private PrescriptionResponse mapToResponse(Prescription prescription) {

        List<PrescriptionItemResponse> items =
                prescriptionItemRepository.findByPrescription_Id(prescription.getId())
                        .stream()
                        .map(this::mapToItemResponse)
                        .toList();

        return new PrescriptionResponse(
                prescription.getId(),
                prescription.getPrescriptionCode(),
                prescription.getEncounter().getId(),
                prescription.getEncounter().getEncounterCode(),
                prescription.getNotes(),
                items,
                prescription.getCreatedAt()
        );
    }

    private PrescriptionItemResponse mapToItemResponse(PrescriptionItem item) {

        Medication medication = item.getMedication();

        return new PrescriptionItemResponse(
                item.getId(),
                medication.getId(),
                medication.getMedicationName(),
                medication.getStrength(),
                medication.getForm(),
                item.getDosage(),
                item.getFrequency(),
                item.getDuration(),
                item.getInstructions()
        );
    }
}