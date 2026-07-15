package com.org.cognizant.services;

import com.org.cognizant.Enum.Status;
import com.org.cognizant.entities.Appointment;
import lombok.Data;

import java.util.Date;
import java.util.List;

public interface AppointmentService {

   public String createAppointement(Appointment appointment);

   public Appointment putStatus(Long id,Status status);

    public List<Appointment> getByPatientId(Long id);

    public List<Appointment> getByDoctorId(Long id);

    void deleteById(Long id);

    List<Appointment> getByDate(Date date1, Date date2);
}