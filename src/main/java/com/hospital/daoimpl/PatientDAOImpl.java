package com.hospital.daoimpl;

import com.hospital.dao.PatientDAO;
import com.hospital.databaseConnection.DatabaseConnection;
import com.hospital.model.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PatientDAOImpl implements PatientDAO {

    @Override
    public void addPatient(Patient patient) {
        String sql = "INSERT INTO patients(first_name,last_name,gender,phone_number,email,date_of_birth) VALUES(?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, patient.getFirstName());
            stmt.setString(2, patient.getLastName());
            stmt.setString(3, patient.getGender());
            stmt.setInt(4, patient.getPhoneNumber());
            stmt.setString(5, patient.getEmail());
            stmt.setDate(6, patient.getDateOfBirth());

            stmt.executeUpdate();
            System.out.println("Patient inserted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updatePatientEmail(int id, String email) {
        String sql = "UPDATE patients SET email=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Patient email updated successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deletePatient(int id) {
        String sql = "DELETE FROM patients WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Patient deleted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}