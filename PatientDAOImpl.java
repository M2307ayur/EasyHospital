package com.hospital.dao.impl;

import com.hospital.dao.PatientDAO;
import com.hospital.model.Patient;
import com.hospital.exception.PatientException;
import com.hospital.utility.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAOImpl implements PatientDAO {

    @Override
    public String addPatient(Patient patient) throws PatientException {
        String res = "Patient not added";
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO patient (name, age, gender, phone, email) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getPhone());
            ps.setString(5, patient.getEmail());
            int x = ps.executeUpdate();
            if (x > 0) res = "Patient added successfully";
        } catch (SQLException e) {
            throw new PatientException(e.getMessage());
        }
        return res;
    }

    @Override
    public Patient getPatientById(int id) throws PatientException {
        Patient patient = null;
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM patient WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                patient = new Patient(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("gender"), rs.getString("phone"), rs.getString("email"));
            } else {
                throw new PatientException("Patient not found with id: " + id);
            }
        } catch (SQLException e) {
            throw new PatientException(e.getMessage());
        }
        return patient;
    }

    @Override
    public List<Patient> getAllPatients() throws PatientException {
        List<Patient> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM patient";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Patient(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("gender"), rs.getString("phone"), rs.getString("email")));
            }
        } catch (SQLException e) {
            throw new PatientException(e.getMessage());
        }
        return list;
    }

    @Override
    public String removePatient(int id) throws PatientException {
        String res = "Patient not removed";
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "DELETE FROM patient WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int x = ps.executeUpdate();
            if (x > 0) res = "Patient removed successfully";
            else throw new PatientException("Patient not found with id: " + id);
        } catch (SQLException e) {
            throw new PatientException(e.getMessage());
        }
        return res;
    }
}
