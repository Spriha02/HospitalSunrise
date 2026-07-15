package com.org.cognizant.controllers;


import com.org.cognizant.entities.Patient;
import com.org.cognizant.services.PatientService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Patient")
@AllArgsConstructor
public class PatientController {

    public final PatientService patientService;

    @PostMapping
     public String createPatient(@RequestBody Patient patient)
    {
        patientService.createPatient(patient);
        return "Record Created";
    }

    @GetMapping
    public List<Patient> createPatient()
    {
        return patientService.getPatient();
    }

    @GetMapping("/{id}")
    public Patient createPatientbyid(@PathVariable Long id)
    {
        return patientService.getPatientId(id);
    }
}
