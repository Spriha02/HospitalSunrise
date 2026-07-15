package com.org.cognizant.controllers;


import com.org.cognizant.Enum.Status;
import com.org.cognizant.entities.Appointment;
import com.org.cognizant.services.AppointmentService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Appointment")

public class AppointmentController {


    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<String> createAppointment(@RequestBody Appointment appointment)
    {
      String m=appointmentService.createAppointement(appointment);

      return ResponseEntity.ok(m);

    }
    @PutMapping("/{id}/status")
    public Appointment putStatus(@PathVariable Long id,@RequestParam Status status)
    {
        return appointmentService.putStatus(id,status);
    }

    @GetMapping("/patientId/{id}")
    public List<Appointment> getBypatientId(@PathVariable Long id)
    {
        return appointmentService.getByPatientId(id);
    }

    @GetMapping("/doctorId/{id}")
    public List<Appointment> getBydoctorId(@PathVariable Long id)
    {
        return appointmentService.getByDoctorId(id);
    }

    @GetMapping("/range")
    public List<Appointment> getByDateRange(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date date1, @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date date2)
    {
        return appointmentService.getByDate(date1,date2);

    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id)
    {
        appointmentService.deleteById(id);
        return "Record Deleted";
    }

}
