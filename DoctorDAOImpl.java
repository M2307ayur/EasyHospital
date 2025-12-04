package com.hospital.dao.impl;

import com.hospital.dao.DoctorDAO;
import com.hospital.model.Doctor;
import com.hospital.exception.DoctorException;
import com.hospital.utility.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAOImpl implements DoctorDAO {

    @Override
    public String addDoctor(Doctor doctor) throws DoctorException {
        String res = "Doctor not added";
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO doctor (name, specialization, phone, email) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getEmail());
            int x = ps.executeUpdate();
            if (x > 0) res = "Doctor added successfully";
        } catch (SQLException e) {
            throw new DoctorException(e.getMessage());
        }
        return res;
    }

    @Override
    public Doctor getDoctorById(int id) throws DoctorException {
        Doctor doctor = null;
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM doctor WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                doctor = new Doctor(rs.getInt("id"), rs.getString("name"), rs.getString("specialization"), rs.getString("phone"), rs.getString("email"));
            } else {
                throw new DoctorException("Doctor not found with id: " + id);
            }
        } catch (SQLException e) {
            throw new DoctorException(e.getMessage());
        }
        return doctor;
    }

    @Override
    public List<Doctor> getAllDoctors() throws DoctorException {
        List<Doctor> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM doctor";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Doctor(rs.getInt("id"), rs.getString("name"), rs.getString("specialization"), rs.getString("phone"), rs.getString("email")));
            }
        } catch (SQLException e) {
            throw new DoctorException(e.getMessage());
        }
        return list;
    }

    @Override
    public List<Doctor> getDoctorsBySpecialization(String specialization) throws DoctorException {
        List<Doctor> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM doctor WHERE specialization = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, specialization);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Doctor(rs.getInt("id"), rs.getString("name"), rs.getString("specialization"), rs.getString("phone"), rs.getString("email")));
            }
        } catch (SQLException e) {
            throw new DoctorException(e.getMessage());
        }
        return list;
    }

    @Override
    public String removeDoctor(int id) throws DoctorException {
        String res = "Doctor not removed";
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "DELETE FROM doctor WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int x = ps.executeUpdate();
            if (x > 0) res = "Doctor removed successfully";
            else throw new DoctorException("Doctor not found with id: " + id);
        } catch (SQLException e) {
            throw new DoctorException(e.getMessage());
        }
        return res;
    }
}
