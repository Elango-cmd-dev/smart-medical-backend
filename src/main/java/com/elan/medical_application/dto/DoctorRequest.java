package com.elan.medical_application.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorRequest {
    private String specialization;
    private String qualifications;
    private Integer experienceYears;
    private String clinicAddress;
    private BigDecimal consultationFee;
}

