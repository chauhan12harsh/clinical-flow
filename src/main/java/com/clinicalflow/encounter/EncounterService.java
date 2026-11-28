
package com.clinicalflow.encounter;

import com.clinicalflow.doctor.Doctor;
import com.clinicalflow.doctor.DoctorRepository;
import com.clinicalflow.encounter.dto.EncounterRequest;
import com.clinicalflow.encounter.dto.EncounterResponse;
import com.clinicalflow.encounter.dto.EncounterUpdateRequest;
import com.clinicalflow.exception.ResourceNotFoundException;
import com.clinicalflow.patient.Patient;
import com.clinicalflow.patient.PatientRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EncounterService {

    private final EncounterRepository encounterRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public EncounterResponse createEncounter(EncounterRequest request) {

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with ID: " + request.getPatientId()
                ));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Doctor not found with ID: " + request.getDoctorId()
                ));

        Encounter encounter = new Encounter();

        encounter.setEncounterCode(generateEncounterCode());
        encounter.setPatient(patient);
        encounter.setDoctor(doctor);
        encounter.setVisitDate(request.getVisitDate());
        encounter.setReason(request.getReason());
        encounter.setStatus(EncounterStatus.SCHEDULED);

        Encounter savedEncounter = encounterRepository.save(encounter);

        return mapToResponse(savedEncounter);
    }

    @Transactional(readOnly = true)
    public List<EncounterResponse> getAllEncounters() {
        return encounterRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public EncounterResponse getEncounterById(UUID id) {
        Encounter encounter = findEncounter(id);
        return mapToResponse(encounter);
    }

    @Transactional(readOnly = true)
    public List<EncounterResponse> getEncountersByPatient(UUID patientId) {

        if (!patientRepository.existsById(patientId)) {
            throw new ResourceNotFoundException(
                    "Patient not found with ID: " + patientId
            );
        }

        return encounterRepository.findByPatientId(patientId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EncounterResponse> getEncountersByDoctor(UUID doctorId) {

        if (!doctorRepository.existsById(doctorId)) {
            throw new ResourceNotFoundException(
                    "Doctor not found with ID: " + doctorId
            );
        }

        return encounterRepository.findByDoctorId(doctorId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional
    public EncounterResponse updateEncounter(
            UUID id,
            EncounterUpdateRequest request) {

        Encounter encounter = findEncounter(id);

        if (request.getVisitDate() != null) {
            encounter.setVisitDate(request.getVisitDate());
        }

        if (request.getReason() != null) {
            encounter.setReason(request.getReason());
        }

        if (request.getDiagnosis() != null) {
            encounter.setDiagnosis(request.getDiagnosis());
        }

        Encounter updatedEncounter = encounterRepository.save(encounter);

        return mapToResponse(updatedEncounter);
    }

    @Transactional
    public String updateEncounterStatus(UUID id, EncounterStatus status) {

        Encounter encounter = findEncounter(id);

        encounter.setStatus(status);

        encounterRepository.save(encounter);

        return "Encounter Updated";
    }

    private Encounter findEncounter(UUID id) {
        return encounterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Encounter not found with ID: " + id
                ));
    }

    private String generateEncounterCode() {
        return "ENC-" + UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();
    }

    private EncounterResponse mapToResponse(Encounter encounter) {

        Patient patient = encounter.getPatient();
        Doctor doctor = encounter.getDoctor();

        return new EncounterResponse(
                encounter.getId(),
                encounter.getEncounterCode(),

                patient.getId(),
                patient.getPatientCode(),
                patient.getFirstName() + " " + patient.getLastName(),

                doctor.getId(),
                doctor.getDoctorCode(),
                doctor.getFirstName() + " " + doctor.getLastName(),

                encounter.getVisitDate(),
                encounter.getReason(),
                encounter.getDiagnosis(),
                encounter.getStatus(),

                encounter.getCreatedAt(),
                encounter.getUpdatedAt()
        );
    }
}
