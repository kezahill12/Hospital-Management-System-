package com.hospital.dao;

import com.hospital.model.Patient;

public interface PatientDAO {
    void addPatient(Patient patient);
    void updatePatientEmail(int id, String email);
    void deletePatient(int id);
}