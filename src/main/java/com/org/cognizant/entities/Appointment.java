package com.org.cognizant.entities;

import com.org.cognizant.Enum.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.Date;

@Entity
@Data
@Table(name = "appointment")
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {

        @Id
        @Column(name = "appointment_id")
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long appointmentId;

        @Column(name = "appointment_date",nullable = false)
        private Date appointmentDate;



        @Enumerated(EnumType.STRING)
        @Column(name = "status")
        private Status status=Status.SCHEDULED;

        @Column(name="reason" ,length = 255,nullable = false)
        private String reason;

        @ManyToOne
        @JoinColumn(name = "doctor_id" ,nullable = false)
        private Doctor doctor;


        @ManyToOne
        @JoinColumn(name = "patient_id" ,nullable = false)
        private Patient patient;



    }
