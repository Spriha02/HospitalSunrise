package com.org.cognizant.entities;

import com.org.cognizant.Enum.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Patient")
@AllArgsConstructor
@NoArgsConstructor
public class Patient {


    @Id
    @Column(name = "patient_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patientId;

    @Column(name = "name",nullable = false,length = 100)
    private  String name;

    @Column(name = "age" ,nullable = false)
    private  Integer age ;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private Gender gender;

   @Column(name = "contact_number" ,length = 15,nullable = false)
    private String contactNumber;


}
