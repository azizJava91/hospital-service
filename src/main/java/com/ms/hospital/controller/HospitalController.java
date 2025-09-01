package com.ms.hospital.controller;

import com.ms.hospital.dto.request.HospitalRequest;
import com.ms.hospital.dto.response.HospitalResponse;

import com.ms.hospital.service.interfaces.HospitalService;
import com.ms.hospital.util.Helper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/hospital")
@RequiredArgsConstructor

public class HospitalController {

    private final HospitalService hospitalService;
    private final Helper helper;

    @PostMapping("/add")
    public HospitalResponse addHospital(@RequestBody HospitalRequest request,
                                        @RequestHeader("role") String role,
                                        @RequestHeader("phoneNumber") String phoneNumber,
                                        @RequestHeader("X-User-Id") String userIdHeader) {

        Long userId = Long.valueOf(userIdHeader);

        helper.checkOrCreateUserByRole(Long.valueOf(userIdHeader), role, phoneNumber);


        return hospitalService.addHospital(request, userId, phoneNumber);
    }
}
//{
//        "sub": "+994709957000",
//        "userId": 1,
//        "userName": "Aziz Niftalizada",
//        "role": "BOSS",
//        "iat": 1756648666,
//        "exp": 1756649566,
//        "iss": "smart-hospital"
//        }