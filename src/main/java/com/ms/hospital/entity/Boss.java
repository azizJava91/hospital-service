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
@Table(name = "boss")
public class Boss {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
}
