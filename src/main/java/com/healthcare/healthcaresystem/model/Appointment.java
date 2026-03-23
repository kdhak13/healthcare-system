package com.healthcare.healthcaresystem.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"doctor_id", "timeSlot"}
    )
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    private boolean emergency;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String timeSlot;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @Version
    private Integer version;

    public boolean isEmergency() {
    return emergency;
}

public void setEmergency(boolean emergency) {
    this.emergency = emergency;
}
}