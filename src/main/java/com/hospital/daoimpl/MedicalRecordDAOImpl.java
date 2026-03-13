package com.hospital.daoimpl;

import com.hospital.dao.MedicalRecordDAO;
import com.hospital.databaseConnection.DatabaseConnection;
import com.hospital.model.MedicalRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MedicalRecordDAOImpl implements MedicalRecordDAO {

    @Override
    public void addMedicalRecord(MedicalRecord mr) {
        String sql = "INSERT INTO medical_records(appointment_id,doctor_id,patient_id,diagnosis,treatment) VALUES(?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, mr.getAppointmentId());
            stmt.setInt(2, mr.getDoctorId());
            stmt.setInt(3, mr.getPatientId());
            stmt.setString(4, mr.getDiagnosis());
            stmt.setString(5, mr.getTreatment());

            stmt.executeUpdate();
            System.out.println("Medical record added successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateMedicalRecordDiagnosis(int id, String diagnosis) {
        String sql = "UPDATE medical_records SET diagnosis=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, diagnosis);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Medical record updated successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteMedicalRecord(int id) {
        String sql = "DELETE FROM medical_records WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Medical record deleted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}