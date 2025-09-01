package com.ms.hospital.util;

import com.ms.hospital.entity.Admin;
import com.ms.hospital.entity.Doctor;
import com.ms.hospital.entity.Patient;
import com.ms.hospital.entity.SuperAdmin;
import com.ms.hospital.exceptions.ResourceNotFoundException;
import com.ms.hospital.repository.AdminRepository;
import com.ms.hospital.repository.DoctorRepository;
import com.ms.hospital.repository.PatientRepository;
import com.ms.hospital.repository.SuperAdminRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class Helper {

    private final DoctorRepository doctorRepository;
    private final AdminRepository adminRepository;
    private final SuperAdminRepository superAdminRepository;
    private final PatientRepository patientRepository;

    public void checkOrCreateUserByRole(Long userId, String role, String phoneNumber) {
        switch (role) {
            case "DOCTOR" -> {
                Doctor existingDoctor = doctorRepository.findByIdAndPhoneNumber(userId, phoneNumber);
                if (existingDoctor != null) {
                    log.info("doctor tapıldı {}", existingDoctor.getPhoneNumber());
                } else {
                    Doctor newDoctor = Doctor.builder()
                            .id(userId)
                            .phoneNumber(phoneNumber)
                            .build();
                    doctorRepository.save(newDoctor);
                    log.info("doctor tapılmadı, yeni doctor insert edildi {}", newDoctor.getPhoneNumber());
                }
            }
            case "ADMIN" -> {
                Admin existingAdmin = adminRepository.findByIdAndPhoneNumber(userId, phoneNumber);
                if (existingAdmin != null) {
                    log.info("admin tapıldı {}", existingAdmin.getPhoneNumber());
                } else {
                    Admin newAdmin = Admin.builder()
                            .id(userId)
                            .phoneNumber(phoneNumber)
                            .build();
                    adminRepository.save(newAdmin);
                    log.info("admin tapılmadı, yeni admin insert edildi {}", newAdmin.getPhoneNumber());
                }
            }
            case "SUPER_ADMIN" -> {
                SuperAdmin existingSuperAdmin = superAdminRepository.findByIdAndPhoneNumber(userId, phoneNumber);
                if (existingSuperAdmin != null) {
                    log.info("super admin tapıldı {}", existingSuperAdmin.getPhoneNumber());
                } else {
                    SuperAdmin newSuperAdmin = SuperAdmin.builder()
                            .id(userId)
                            .phoneNumber(phoneNumber)
                            .build();
                    superAdminRepository.save(newSuperAdmin);
                    log.info("super admin tapılmadı, yeni super admin insert edildi {}", newSuperAdmin.getPhoneNumber());
                }
            }
            case "USER" -> {
                Patient existingPatient = patientRepository.findByIdAndPhoneNumber(userId, phoneNumber);
                if (existingPatient != null) {
                    log.info("patient tapıldı {}", existingPatient.getPhoneNumber());
                } else {
                    Patient newPatient = Patient.builder()
                            .id(userId)
                            .phoneNumber(phoneNumber)
                            .build();
                    patientRepository.save(newPatient);
                    log.info("patient tapılmadı, yeni patient insert edildi {}", newPatient.getPhoneNumber());
                }
            }
            default -> throw new ResourceNotFoundException("Unknown role: " + role);
        }
    }

}


