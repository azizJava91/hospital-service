package com.ms.hospital.controller;

import com.ms.hospital.dto.response.DoctorResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctor")
@RequiredArgsConstructor

public class DoctorController {


    @GetMapping("/list")
    public List<DoctorResponse>doctorList (@RequestHeader("Authorization") String registerToken) {

        return null;
    }




}