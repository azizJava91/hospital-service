package com.ms.hospital.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;


@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "doctors")
public class Doctor {
    @Id
    Long id;
    String fullName;
    String about;
    String phoneNumber;
    @ManyToOne
    @JoinColumn(name = "hospital_id")
    Hospital hospital;
}
