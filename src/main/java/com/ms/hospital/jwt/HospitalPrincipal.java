package com.ms.hospital.jwt;

import lombok.Data;

@Data
public class HospitalPrincipal {

    private final Long userId;
    private final String phoneNumber;
}
