package com.ms.hospital.service.interfaces;

import com.ms.hospital.dto.request.HospitalRequest;
import com.ms.hospital.dto.response.HospitalResponse;

public interface HospitalService {
    HospitalResponse addHospital(HospitalRequest request, Long userIdHeader, String phoneNumber);
}
