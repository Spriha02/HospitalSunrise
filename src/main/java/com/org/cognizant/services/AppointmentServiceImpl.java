package com.org.cognizant.services;

import com.org.cognizant.Enum.Status;
import com.org.cognizant.entities.Appointment;
import com.org.cognizant.entities.Doctor;
import com.org.cognizant.entities.Patient;
import com.org.cognizant.repositories.AppointmentRepo;
import com.org.cognizant.repositories.DoctorRepo;
import com.org.cognizant.repositories.PatientRepo;
import com.org.cognizant.services.AppointmentService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepo appointmentRepo;
    private final DoctorRepo doctorRepo;
    private final PatientRepo patientRepo;

    @Override
    public String createAppointement(Appointment appointment) {

        Doctor doctor = doctorRepo.findById(appointment.getDoctor().getDoctorId())
                .orElseThrow(()->new RuntimeException("Docter not found"));

        Patient patient = patientRepo.findById(
                        appointment.getPatient().getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        Appointment existingAppointment =
                appointmentRepo.findByDoctor_DoctorIdAndAppointmentDate(
                        doctor.getDoctorId(),
                        appointment.getAppointmentDate());

        if (existingAppointment != null &&
                existingAppointment.getStatus() == Status.SCHEDULED) {

            return "No Slot Available";
        }

        appointmentRepo.save(appointment);
        return "Appointment Created";
    }

    @Override
    public Appointment putStatus(Long id,Status status) {

        Appointment appointment=appointmentRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Appointment not found"));

        appointment.setStatus(status);

        return appointmentRepo.save(appointment);


    }

    @Override
    public List<Appointment> getByPatientId(Long id) {

        List<Appointment> appointment=appointmentRepo.findByPatient_PatientId(id);
        return appointment;
    }
    @Override
    public List<Appointment> getByDoctorId(Long id) {

        List<Appointment> appointment=appointmentRepo.findByDoctor_DoctorId(id);
        return appointment;
    }

    @Override
    public void deleteById(Long id) {
        appointmentRepo.deleteById(id);
    }


    @Override
    public List<Appointment> getByDate(Date date1, Date date2) {
        return appointmentRepo.findByAppointmentDateBetween(date1,date2);
    }
}