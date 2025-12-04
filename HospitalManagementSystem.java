package com.hospital.main;

import com.hospital.dao.DoctorDAO;
import com.hospital.dao.PatientDAO;
import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.impl.DoctorDAOImpl;
import com.hospital.dao.impl.PatientDAOImpl;
import com.hospital.dao.impl.AppointmentDAOImpl;
import com.hospital.exception.DoctorException;
import com.hospital.exception.PatientException;
import com.hospital.exception.LoginException;
import com.hospital.model.Doctor;
import com.hospital.model.Patient;
import com.hospital.model.Appointment;
import com.hospital.utility.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

public class HospitalManagementSystem {

    private static final Scanner sc = new Scanner(System.in);
    private static DoctorDAO doctorDAO = new DoctorDAOImpl();
    private static PatientDAO patientDAO = new PatientDAOImpl();
    private static AppointmentDAO appointmentDAO = new AppointmentDAOImpl();

    public static void main(String[] args) {
        System.out.println("=== Hospital Management System (Improved) ===");
        try {
            ensureDatabaseAccessible();
        } catch (Exception e) {
            System.out.println("Database not accessible: " + e.getMessage());
            System.out.println("Please run the sql/schema.sql script and configure DB credentials in DBUtil.java");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n1. Admin Login\n2. Exit");
            System.out.print("Choose: ");
            String ch = sc.nextLine();
            switch (ch) {
                case "1":
                    try {
                        adminLogin();
                        adminMenu();
                    } catch (LoginException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "2": running = false; break;
                default: System.out.println("Invalid choice"); break;
            }
        }

        System.out.println("Exiting application. Goodbye!"); 
    }

    private static void ensureDatabaseAccessible() throws Exception {
        try (Connection conn = DBUtil.getConnection()) {
            // try a simple query
            PreparedStatement ps = conn.prepareStatement("SELECT 1");
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) throw new Exception("DB check failed");
        }
    }

    private static void adminLogin() throws LoginException {
        System.out.print("Enter admin username: "); String user = sc.nextLine();
        System.out.print("Enter admin password: "); String pass = sc.nextLine();
        // simple DB check
        try (Connection conn = DBUtil.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM admin WHERE username = ? AND password = ?");
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) throw new LoginException("Invalid admin credentials");
            System.out.println("Login successful. Welcome, " + user + "!"); 
        } catch (Exception e) {
            throw new LoginException(e.getMessage());
        }
    }

    private static void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Doctor Management");
            System.out.println("2. Patient Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Logout");
            System.out.print("Choose: ");
            String ch = sc.nextLine();
            switch (ch) {
                case "1": doctorMenu(); break;
                case "2": patientMenu(); break;
                case "3": appointmentMenu(); break;
                case "4": back = true; break;
                default: System.out.println("Invalid choice"); break;
            }
        }
    }

    private static void doctorMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Doctor Menu ---");
            System.out.println("1. Add Doctor\n2. View All Doctors\n3. Search by ID\n4. Search by Specialization\n5. Remove Doctor\n6. Back");
            System.out.print("Choose: ");
            String ch = sc.nextLine();
            try {
                switch (ch) {
                    case "1": addDoctor(); break;
                    case "2": viewAllDoctors(); break;
                    case "3": searchDoctorById(); break;
                    case "4": searchDoctorBySpecialization(); break;
                    case "5": removeDoctor(); break;
                    case "6": back = true; break;
                    default: System.out.println("Invalid choice"); break;
                }
            } catch (DoctorException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addDoctor() throws DoctorException {
        System.out.print("Enter name: "); String name = sc.nextLine();
        System.out.print("Enter specialization: "); String spec = sc.nextLine();
        System.out.print("Enter phone: "); String phone = sc.nextLine();
        System.out.print("Enter email: "); String email = sc.nextLine();
        Doctor d = new Doctor(name, spec, phone, email);
        System.out.println(doctorDAO.addDoctor(d));
    }

    private static void viewAllDoctors() throws DoctorException {
        List<Doctor> list = doctorDAO.getAllDoctors();
        list.forEach(System.out::println);
    }

    private static void searchDoctorById() throws DoctorException {
        System.out.print("Enter doctor id: "); int id = Integer.parseInt(sc.nextLine());
        System.out.println(doctorDAO.getDoctorById(id));
    }

    private static void searchDoctorBySpecialization() throws DoctorException {
        System.out.print("Enter specialization: "); String spec = sc.nextLine();
        List<Doctor> list = doctorDAO.getDoctorsBySpecialization(spec);
        if (list.isEmpty()) System.out.println("No doctors found for specialization: " + spec);
        else list.forEach(System.out::println);
    }

    private static void removeDoctor() throws DoctorException {
        System.out.print("Enter doctor id to remove: "); int id = Integer.parseInt(sc.nextLine());
        System.out.println(doctorDAO.removeDoctor(id));
    }

    private static void patientMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Patient Menu ---");
            System.out.println("1. Register Patient\n2. View All Patients\n3. Search Patient by ID\n4. Remove Patient\n5. Back");
            System.out.print("Choose: ");
            String ch = sc.nextLine();
            try {
                switch (ch) {
                    case "1": registerPatient(); break;
                    case "2": viewAllPatients(); break;
                    case "3": searchPatientById(); break;
                    case "4": removePatient(); break;
                    case "5": back = true; break;
                    default: System.out.println("Invalid choice"); break;
                }
            } catch (PatientException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void registerPatient() throws PatientException {
        System.out.print("Enter name: "); String name = sc.nextLine();
        System.out.print("Enter age: "); int age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter gender: "); String gender = sc.nextLine();
        System.out.print("Enter phone: "); String phone = sc.nextLine();
        System.out.print("Enter email: "); String email = sc.nextLine();
        Patient p = new Patient(name, age, gender, phone, email);
        System.out.println(patientDAO.addPatient(p));
    }

    private static void viewAllPatients() throws PatientException {
        List<Patient> list = patientDAO.getAllPatients();
        list.forEach(System.out::println);
    }

    private static void searchPatientById() throws PatientException {
        System.out.print("Enter patient id: "); int id = Integer.parseInt(sc.nextLine());
        System.out.println(patientDAO.getPatientById(id));
    }

    private static void removePatient() throws PatientException {
        System.out.print("Enter patient id to remove: "); int id = Integer.parseInt(sc.nextLine());
        System.out.println(patientDAO.removePatient(id));
    }

    private static void appointmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Appointment Menu ---");
            System.out.println("1. Book Appointment\n2. View Appointments by Patient\n3. View Appointments by Doctor\n4. Back");
            System.out.print("Choose: ");
            String ch = sc.nextLine();
            try {
                switch (ch) {
                    case "1": bookAppointment(); break;
                    case "2": viewAppointmentsByPatient(); break;
                    case "3": viewAppointmentsByDoctor(); break;
                    case "4": back = true; break;
                    default: System.out.println("Invalid choice"); break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void bookAppointment() throws PatientException, DoctorException {
        System.out.print("Enter patient id: "); int pid = Integer.parseInt(sc.nextLine());
        System.out.print("Enter doctor id: "); int did = Integer.parseInt(sc.nextLine());
        System.out.print("Enter appointment date (YYYY-MM-DD): "); LocalDate date = LocalDate.parse(sc.nextLine());
        System.out.print("Enter appointment time (HH:MM, 24-hour): "); LocalTime time = LocalTime.parse(sc.nextLine() + ":00");
        System.out.print("Any remarks: "); String remarks = sc.nextLine();
        Appointment a = new Appointment(pid, did, date, time, remarks);
        System.out.println(appointmentDAO.bookAppointment(a));
    }

    private static void viewAppointmentsByPatient() throws PatientException {
        System.out.print("Enter patient id: "); int pid = Integer.parseInt(sc.nextLine());
        List<Appointment> list = appointmentDAO.getAppointmentsByPatient(pid);
        if (list.isEmpty()) System.out.println("No appointments found for patient id: " + pid);
        else list.forEach(System.out::println);
    }

    private static void viewAppointmentsByDoctor() throws DoctorException {
        System.out.print("Enter doctor id: "); int did = Integer.parseInt(sc.nextLine());
        List<Appointment> list = appointmentDAO.getAppointmentsByDoctor(did);
        if (list.isEmpty()) System.out.println("No appointments found for doctor id: " + did);
        else list.forEach(System.out::println);
    }
}
