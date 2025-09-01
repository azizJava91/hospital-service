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
@Table(name = "hospitals")
public class Hospital {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;
    String address;
    String type;
    String contactNumber;
    String email;
    String status;

    @ManyToOne
    @JoinColumn(name = "super_admin_id")
    SuperAdmin superAdmin;
    @Builder.Default

    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Admin> adminList = new ArrayList<>();
    @Builder.Default

    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Doctor> doctorList = new ArrayList<>();

}
