package com.xworkz.hospital.service;

import com.xworkz.hospital.dao.PatientDao;
import com.xworkz.hospital.dao.PatientDaoImpl;
import com.xworkz.hospital.dto.PatientDTO;

public class PatientServiceImpl implements PatientService{
    @Override
    public String savePatient(PatientDTO patientDTO) {
        if(patientDTO.getPatientName()==null ||
             patientDTO.getPatientName().isBlank()){
            return "invalid patient name";

        }
        if(patientDTO.getAge()<=0){
            return "invalid patient age";

        }
        if(patientDTO.getGender()==null ||
        patientDTO.getGender().isBlank()){
            return "invalid gender";
        }
        if (patientDTO.getAddress() ==null ||
            patientDTO.getAddress().isBlank()){
            return "invalid address";
        }
        PatientDao patientDao = new PatientDaoImpl();
        return patientDao.savePatient(patientDTO);



    }
}
