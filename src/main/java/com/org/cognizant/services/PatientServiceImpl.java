package com.org.cognizant.services;

import com.org.cognizant.entities.Doctor;
import com.org.cognizant.entities.Patient;
import com.org.cognizant.repositories.PatientRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
public class PatientServiceImpl implements PatientService{


    private final PatientRepo patientRepo;
    @Override
    public Patient createPatient(Patient patient) {
        return patientRepo.save(patient);
    }

    @Override
    public List<Patient>  getPatient()
    {
        return  patientRepo.findAll();
    }

    @Override
    public Patient getPatientId(Long id)
    {
        return  patientRepo.findById(id).orElse(null);
    }
}
