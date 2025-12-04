package com.hospital.dao;

import com.hospital.model.Doctor;
import com.hospital.exception.DoctorException;
import java.util.List;

public interface DoctorDAO {
    String addDoctor(Doctor doctor) throws DoctorException;
    Doctor getDoctorById(int id) throws DoctorException;
    List<Doctor> getAllDoctors() throws DoctorException;
    List<Doctor> getDoctorsBySpecialization(String specialization) throws DoctorException;
    String removeDoctor(int id) throws DoctorException;
}
