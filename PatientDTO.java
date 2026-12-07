package com.xworkz.hospital.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor@AllArgsConstructor
@ToString

public class PatientDTO {

    private int patientId;
    private String patientName;
    private int age;
    private String gender;
    private long phoneNumber;
    private String Address;


}
