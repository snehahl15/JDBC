package com.xworkz.hospital.controller;

import com.xworkz.hospital.dto.PatientDTO;
import com.xworkz.hospital.service.PatientService;
import com.xworkz.hospital.service.PatientServiceImpl;

public class PatientController {
    public String savePatient(PatientDTO patientDTO){

        PatientService patientService = new PatientServiceImpl();
        /*System.out.println("patient controller");
        System.out.println(patientDTO.getPatientName());*/

        return patientService.savePatient(patientDTO);

    }
}
