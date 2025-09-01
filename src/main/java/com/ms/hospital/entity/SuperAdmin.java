package com.ms.hospital.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;


@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "super_admins")
public class SuperAdmin {
    @Id
    Long id;
    String fullName;
    String role;
    String about;
    String phoneNumber;

    @Builder.Default
    @OneToMany(mappedBy = "superAdmin", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Hospital> hospitals = new ArrayList<>();


}
