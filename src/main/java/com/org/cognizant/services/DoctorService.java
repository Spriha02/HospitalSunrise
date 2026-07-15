package com.org.cognizant.services;
import com.org.cognizant.entities.Doctor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface DoctorService {
     public Doctor addDoctorDetail(Doctor doctor);
     public List<Doctor> getDoctordetail();
     public Doctor getDoctordetailbyId(Long id);
     public  List<Doctor> getDoctorbySpec(String specialization);
}
