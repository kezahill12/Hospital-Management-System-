package com.hospital.daoimpl;

import com.hospital.dao.AppointmentDAO;
import com.hospital.databaseConnection.DatabaseConnection;
import com.hospital.model.Appointment;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AppointmentDAOImpl implements AppointmentDAO {

    @Override
    public void addAppointment(Appointment appointment) {
        String sql = "INSERT INTO appointments(appointment_date,status,doctor_id,patient_id) VALUES(?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, appointment.getAppointmentDate());
            stmt.setString(2, appointment.getStatus());
            stmt.setInt(3, appointment.getDoctorId());
            stmt.setInt(4, appointment.getPatientId());

            stmt.executeUpdate();
            System.out.println("Appointment added successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateAppointmentStatus(int id, String status) {
        String sql = "UPDATE appointments SET status=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Appointment status updated successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteAppointment(int id) {
        String sql = "DELETE FROM appointments WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Appointment deleted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}