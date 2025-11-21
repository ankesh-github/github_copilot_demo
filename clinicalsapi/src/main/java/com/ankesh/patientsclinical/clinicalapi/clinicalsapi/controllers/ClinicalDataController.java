package com.ankesh.patientsclinical.clinicalapi.clinicalsapi.controllers;

import com.ankesh.patientsclinical.clinicalapi.clinicalsapi.dto.ClinicalDataRequest;
import com.ankesh.patientsclinical.clinicalapi.clinicalsapi.models.ClinicalData;
import com.ankesh.patientsclinical.clinicalapi.clinicalsapi.models.Patient;
import com.ankesh.patientsclinical.clinicalapi.clinicalsapi.repos.ClinicalDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ankesh.patientsclinical.clinicalapi.clinicalsapi.repos.PatientRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clinicaldata")
public class ClinicalDataController {

    @Autowired
    private ClinicalDataRepository clinicalDataRepository;

    @Autowired
    private PatientRepository patientRepository;

    // Create new clinical data
    @PostMapping
    public ClinicalData createClinicalData(@RequestBody ClinicalData clinicalData) {
        return clinicalDataRepository.save(clinicalData);
    }

    // Get all clinical data
    @GetMapping
    public List<ClinicalData> getAllClinicalData() {
        return clinicalDataRepository.findAll();
    }

    // Get clinical data by ID
    @GetMapping("/{id}")
    public ResponseEntity<ClinicalData> getClinicalDataById(@PathVariable int id) {
        Optional<ClinicalData> clinicalData = clinicalDataRepository.findById(id);
        return clinicalData.map(ResponseEntity::ok)
                           .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update clinical data
    @PutMapping("/{id}")
    public ResponseEntity<ClinicalData> updateClinicalData(@PathVariable int id, @RequestBody ClinicalData clinicalDataDetails) {
        Optional<ClinicalData> optionalClinicalData = clinicalDataRepository.findById(id);
        if (optionalClinicalData.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        ClinicalData clinicalData = optionalClinicalData.get();
        clinicalData.setComponentName(clinicalDataDetails.getComponentName());
        clinicalData.setComponentValue(clinicalDataDetails.getComponentValue());
        clinicalData.setMeasuredDateTime(clinicalDataDetails.getMeasuredDateTime());
        clinicalData.setPatient(clinicalDataDetails.getPatient());
        ClinicalData updatedClinicalData = clinicalDataRepository.save(clinicalData);
        return ResponseEntity.ok(updatedClinicalData);
    }

    // Delete clinical data
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClinicalData(@PathVariable int id) {
        if (!clinicalDataRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        clinicalDataRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // method that recievespatient ID and clinical data and saves it to the database
    
    @PostMapping("/clinicals")
    public ClinicalData saveClinicalData(@RequestBody ClinicalDataRequest request){
        ClinicalData clinicalData = new ClinicalData();
        clinicalData.setComponentName(request.getComponentName());
        clinicalData.setComponentValue(request.getComponentValue());

        Patient patient = patientRepository.findById(request.getPatientId().intValue()).get();
        clinicalData.setPatient(patient);
        return clinicalDataRepository.save(clinicalData);
    

    }
}