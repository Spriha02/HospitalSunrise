package com.org.cognizant.services;


import com.org.cognizant.entities.Doctor;
import com.org.cognizant.repositories.DoctorRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepo doctorRepo;

    @Override
    public Doctor addDoctorDetail(Doctor doctor) {
        return doctorRepo.save(doctor);
    }

    @Override
    public List<Doctor> getDoctordetail() {
        return doctorRepo.findAll();
    }

    @Override
    public Doctor getDoctordetailbyId(Long id) {
        return doctorRepo.findById(id).orElse(null);
    }

    @Override
    public List<Doctor> getDoctorbySpec(String specialization)
    {
        return doctorRepo.findBySpecialization(specialization);
    }
}
