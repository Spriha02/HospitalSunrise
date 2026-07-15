package com.org.cognizant.controllers;

import com.org.cognizant.entities.Doctor;
import com.org.cognizant.services.DoctorService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
@AllArgsConstructor
public class DocterController {

    private final DoctorService docterService;

    @PostMapping
    public String addDocterDetail(@RequestBody Doctor doctor)

    {
         docterService.addDoctorDetail(doctor);
        return "Detail Inserted";
    }

    @GetMapping
    public List<Doctor> getDoctordetail()
    {
        return docterService.getDoctordetail();
    }

    @GetMapping("/{id}")
    public Doctor getDoctordetail(@PathVariable Long id)
    {
        return docterService.getDoctordetailbyId(id);
    }

    @GetMapping({"/spec"})
    public List<Doctor> doctorbySpec(@RequestParam String specialization)
    {
      return docterService.getDoctorbySpec(specialization);
    }




}
