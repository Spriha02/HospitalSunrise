package com.org.cognizant.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;


@Entity
@Data
@Table(name = "Doctor")
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctor_id")
    private Long doctorId;

    @Column(name = "name" ,nullable=false ,length = 100 )
    private String name;

    @Column(name = "specialization", nullable=false ,length=100)
    private String specialization;


    @Column(name = "experience_years" ,nullable = false)
    private Integer experience_years;

    @Column(name = "consultation_fee" )
    private Double consultation_fee=0.00;
}
