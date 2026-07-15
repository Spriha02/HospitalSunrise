package com.org.cognizant.services;

import com.org.cognizant.entities.Doctor;
import com.org.cognizant.entities.Patient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PatientService {
    public Patient createPatient(Patient patient);
    public List<Patient> getPatient();
    public Patient  getPatientId(Long id);



}
