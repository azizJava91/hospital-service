package com.ms.hospital.service.impl;

import com.ms.hospital.dto.request.HospitalRequest;
import com.ms.hospital.dto.response.HospitalResponse;
import com.ms.hospital.entity.Hospital;
import com.ms.hospital.entity.SuperAdmin;
import com.ms.hospital.exceptions.MissingFieldException;
import com.ms.hospital.exceptions.UserNotFoundException;
import com.ms.hospital.repository.HospitalRepository;
import com.ms.hospital.repository.SuperAdminRepository;
import com.ms.hospital.service.interfaces.HospitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HospitalServiceImpl implements HospitalService {

    private final SuperAdminRepository superAdminRepository;
    private final HospitalRepository hospitalRepository;

    @Override
    public HospitalResponse addHospital(HospitalRequest request, Long userIdHeader, String phoneNumber) {
        if (request.getName() == null || request.getAddress() == null || request.getType() == null
                || request.getContactNumber() == null || request.getEmail() == null) {
            throw new MissingFieldException("Məlumatlar əksikdir");
        }
        SuperAdmin superAdmin = superAdminRepository.findByIdAndPhoneNumber(userIdHeader, phoneNumber);

        if (superAdmin == null) {
            throw new UserNotFoundException("İstifadəçi tapılmadı");
        }
        Hospital hospital = Hospital.builder()
                .name(request.getName())
                .address(request.getAddress())
                .type(request.getType())
                .contactNumber(request.getContactNumber())
                .email(request.getEmail())
                .status(request.getStatus())
                .superAdmin(superAdmin)
                .build();
        hospitalRepository.save(hospital);


        return HospitalResponse.builder().message(hospital.getName()+" yadda saxlanıldı").build();
    }
}
