
package com.clinicalflow.encounter;

import com.clinicalflow.common.BaseEntity;
import com.clinicalflow.doctor.Doctor;
import com.clinicalflow.patient.Patient;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "encounters")
@Getter
@Setter
@NoArgsConstructor
public class Encounter extends BaseEntity {


    @Column(nullable = false, unique = true)
    private String encounterCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Column(nullable = false)
    private LocalDateTime visitDate;

    @Column(nullable = false)
    private String reason;

    private String diagnosis;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EncounterStatus status;

}
