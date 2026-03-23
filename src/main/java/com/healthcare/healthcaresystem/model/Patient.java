package com.healthcare.healthcaresystem.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Version;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    @Version
private int version;
}