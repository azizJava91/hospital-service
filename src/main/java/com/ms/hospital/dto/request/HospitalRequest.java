package com.ms.hospital.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalRequest {
    String name;
    String address;
    String type;
    String contactNumber;
    String email;
    String status;

}
