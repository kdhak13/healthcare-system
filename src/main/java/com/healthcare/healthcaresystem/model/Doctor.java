package com.healthcare.healthcaresystem.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int priority;   // higher = more preferred
    private String name;

    
    private String specialization;
    public int getPriority() {
    return priority;
}
}