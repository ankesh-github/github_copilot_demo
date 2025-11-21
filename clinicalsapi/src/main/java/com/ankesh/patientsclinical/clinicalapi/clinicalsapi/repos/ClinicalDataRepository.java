package com.ankesh.patientsclinical.clinicalapi.clinicalsapi.repos;
                        
import com.ankesh.patientsclinical.clinicalapi.clinicalsapi.models.ClinicalData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClinicalDataRepository extends JpaRepository<ClinicalData, Integer> {
    // Custom query methods can be added here if needed
}