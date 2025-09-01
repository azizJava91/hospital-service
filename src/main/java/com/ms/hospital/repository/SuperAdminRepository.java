package com.ms.hospital.repository;

import com.ms.hospital.entity.Patient;
import com.ms.hospital.entity.SuperAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SuperAdminRepository extends JpaRepository<SuperAdmin, Long> {
    SuperAdmin findByIdAndPhoneNumber(Long userId, String phoneNumber);
}
