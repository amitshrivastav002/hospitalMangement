package com.FinalHospitalMangement.com.Final.Hospital.Mangement.Service;


import com.FinalHospitalMangement.com.Final.Hospital.Mangement.Entity.Patient;//

import com.FinalHospitalMangement.com.Final.Hospital.Mangement.Repository.PatientRepository;


import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor


public class PatientService{
    private final PatientRepository patientRepository;

    public Patient getPatientById(Long id) {

        // Patient p2=patientRepository.findById(id).orElseThrow();
        return patientRepository.findById(id).orElseThrow();

    }
}

