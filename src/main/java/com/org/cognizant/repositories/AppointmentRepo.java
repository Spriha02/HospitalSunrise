package com.org.cognizant.repositories;

import com.org.cognizant.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepo extends JpaRepository<Appointment,Long> {
    public Appointment findByDoctor_DoctorIdAndAppointmentDate(Long doctor_id, Date appointment_date);
    public List<Appointment> findByDoctor_DoctorId(Long id);
    public List<Appointment> findByPatient_PatientId(Long id);
    public List<Appointment> findByAppointmentDateBetween(Date date1,Date date2);
}
