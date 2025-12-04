package com.hospital.dao;

import com.hospital.model.Appointment;
import com.hospital.exception.PatientException;
import com.hospital.exception.DoctorException;
import java.util.List;

public interface AppointmentDAO {
    String bookAppointment(Appointment appt) throws PatientException, DoctorException;
    java.util.List<Appointment> getAppointmentsByPatient(int patientId) throws PatientException;
    java.util.List<Appointment> getAppointmentsByDoctor(int doctorId) throws DoctorException;
}
