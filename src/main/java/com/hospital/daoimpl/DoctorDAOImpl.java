package com.hospital.daoimpl;

import com.hospital.dao.DoctorDAO;
import com.hospital.databaseConnection.DatabaseConnection;
import com.hospital.model.Doctor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DoctorDAOImpl implements DoctorDAO {

    @Override
    public void addDoctor(Doctor doctor) {
        String sql = "INSERT INTO doctors(first_name,last_name,specialty,phone_number,email) VALUES(?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, doctor.getFirstName());
            stmt.setString(2, doctor.getLastName());
            stmt.setString(3, doctor.getSpecialty());
            stmt.setInt(4, doctor.getPhoneNumber());
            stmt.setString(5, doctor.getEmail());

            stmt.executeUpdate();
            System.out.println("Doctor inserted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateDoctorEmail(int id, String email) {
        String sql = "UPDATE doctors SET email=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Doctor email updated successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteDoctor(int id) {
        String sql = "DELETE FROM doctors WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Doctor deleted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}