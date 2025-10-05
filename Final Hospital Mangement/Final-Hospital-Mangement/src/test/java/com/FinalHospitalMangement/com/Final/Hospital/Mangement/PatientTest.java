package com.FinalHospitalMangement.com.Final.Hospital.Mangement;

import com.FinalHospitalMangement.com.Final.Hospital.Mangement.Entity.Patient;

import com.FinalHospitalMangement.com.Final.Hospital.Mangement.Repository.PatientRepository;

import com.FinalHospitalMangement.com.Final.Hospital.Mangement.Service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTest {


    private PatientRepository patientRepository;


    private PatientService patientService;


    @Test
    public void PatientRepositoryTest() {
        // Save a sample patient

        List<Patient> patientList=patientRepository.findAll();
        System.out.println(patientList);


    }
    @Test
    public void patientServiceMethod(){
        Patient patients=patientService.getPatientById(1L);
        System.out.println(patients);
    }

}
