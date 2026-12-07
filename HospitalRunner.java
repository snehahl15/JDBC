package com.xworkz.hospital.runner;

import com.xworkz.hospital.controller.PatientController;
import com.xworkz.hospital.dto.PatientDTO;

public class HospitalRunner {
    public static void main(String[] args) {
        PatientDTO[] patients = {
                new PatientDTO(0, "Asha", 24, "Female", 9876543211L, "Tumakuru"),
                new PatientDTO(0, "Rahul", 28, "Male", 9876543212L, "Bengaluru"),
                new PatientDTO(0, "Priya", 22, "Female", 9876543213L, "Mysuru"),
                new PatientDTO(0, "Kiran", 30, "Male", 9876543214L, "Hassan"),
                new PatientDTO(0, "Sneha", 21, "Female", 9876543215L, "Tumakuru"),
                new PatientDTO(0, "Arjun", 35, "Male", 9876543216L, "Mandya"),
                new PatientDTO(0, "Divya", 26, "Female", 9876543217L, "Bengaluru"),
                new PatientDTO(0, "Manoj", 32, "Male", 9876543218L, "Chitradurga"),
                new PatientDTO(0, "Pooja", 25, "Female", 9876543219L, "Mysuru"),
                new PatientDTO(0, "Rakesh", 29, "Male", 9876543220L, "Tumakuru"),
                new PatientDTO(0,"naga",34,"male",8767890987L,"Sira")
        };




        PatientController patientController = new PatientController();
        for (PatientDTO patient:patients){
           String result= patientController.savePatient(patient);
            System.out.println(result);
        }

    }
}
