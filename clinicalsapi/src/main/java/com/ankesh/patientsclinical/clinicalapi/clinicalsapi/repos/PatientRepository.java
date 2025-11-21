package com.ankesh.patientsclinical.clinicalapi.clinicalsapi.repos;

import com.ankesh.patientsclinical.clinicalapi.clinicalsapi.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {
    // Additional query methods can be defined here if needed
}