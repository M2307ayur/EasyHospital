package com.hospital.dao;

import com.hospital.model.Patient;
import com.hospital.exception.PatientException;
import java.util.List;

public interface PatientDAO {
    String addPatient(Patient patient) throws PatientException;
    Patient getPatientById(int id) throws PatientException;
    List<Patient> getAllPatients() throws PatientException;
    String removePatient(int id) throws PatientException;
}
