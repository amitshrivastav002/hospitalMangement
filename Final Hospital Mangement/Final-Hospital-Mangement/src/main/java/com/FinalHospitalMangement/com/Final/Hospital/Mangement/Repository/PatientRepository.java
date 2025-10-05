package com.FinalHospitalMangement.com.Final.Hospital.Mangement.Repository;

import com.FinalHospitalMangement.com.Final.Hospital.Mangement.Entity.Patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
}
