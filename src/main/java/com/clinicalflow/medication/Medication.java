package com.clinicalflow.medication;

import com.clinicalflow.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "medications",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"medication_name", "strength", "form"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Medication extends BaseEntity {

    @Column(nullable = false)
    private String medicationName;

    private String description;

    @Column(nullable = false)
    private String strength;

    @Column(nullable = false)
    private String form;
}