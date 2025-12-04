package com.hospital.dao.impl;

import com.hospital.dao.AppointmentDAO;
import com.hospital.model.Appointment;
import com.hospital.exception.PatientException;
import com.hospital.exception.DoctorException;
import com.hospital.utility.DBUtil;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAOImpl implements AppointmentDAO {

    @Override
    public String bookAppointment(Appointment appt) throws PatientException, DoctorException {
        String res = "Appointment not booked";
        // Basic validation: check patient and doctor exist
        try (Connection conn = DBUtil.getConnection()) {
            // check patient
            PreparedStatement p1 = conn.prepareStatement("SELECT id FROM patient WHERE id = ?");
            p1.setInt(1, appt.getPatientId());
            ResultSet r1 = p1.executeQuery();
            if (!r1.next()) throw new PatientException("Patient not found with id: " + appt.getPatientId());

            // check doctor
            PreparedStatement p2 = conn.prepareStatement("SELECT id FROM doctor WHERE id = ?");
            p2.setInt(1, appt.getDoctorId());
            ResultSet r2 = p2.executeQuery();
            if (!r2.next()) throw new DoctorException("Doctor not found with id: " + appt.getDoctorId());

            String sql = "INSERT INTO appointment (patient_id, doctor_id, appointment_date, appointment_time, remarks) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, appt.getPatientId());
            ps.setInt(2, appt.getDoctorId());
            ps.setDate(3, Date.valueOf(appt.getAppointmentDate()));
            ps.setTime(4, Time.valueOf(appt.getAppointmentTime()));
            ps.setString(5, appt.getRemarks());
            int x = ps.executeUpdate();
            if (x > 0) res = "Appointment booked successfully";
        } catch (SQLException e) {
            throw new DoctorException(e.getMessage());
        }
        return res;
    }

    @Override
    public java.util.List<Appointment> getAppointmentsByPatient(int patientId) throws PatientException {
        java.util.List<Appointment> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM appointment WHERE patient_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Appointment a = new Appointment(rs.getInt("id"), rs.getInt("patient_id"), rs.getInt("doctor_id"),
                        rs.getDate("appointment_date").toLocalDate(), rs.getTime("appointment_time").toLocalTime(), rs.getString("remarks"));
                list.add(a);
            }
        } catch (SQLException e) {
            throw new PatientException(e.getMessage());
        }
        return list;
    }

    @Override
    public java.util.List<Appointment> getAppointmentsByDoctor(int doctorId) throws DoctorException {
        java.util.List<Appointment> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM appointment WHERE doctor_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, doctorId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Appointment a = new Appointment(rs.getInt("id"), rs.getInt("patient_id"), rs.getInt("doctor_id"),
                        rs.getDate("appointment_date").toLocalDate(), rs.getTime("appointment_time").toLocalTime(), rs.getString("remarks"));
                list.add(a);
            }
        } catch (SQLException e) {
            throw new DoctorException(e.getMessage());
        }
        return list;
    }
}
