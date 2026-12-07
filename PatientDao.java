package com.xworkz.hospital.dao;

import com.xworkz.hospital.dto.PatientDTO;

public interface PatientDao {
    String savePatient(PatientDTO patientDTO);
}
