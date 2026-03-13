package com.hospital.dao;

import com.hospital.model.Doctor;

public interface DoctorDAO {
    void addDoctor(Doctor doctor);
    void updateDoctorEmail(int id, String email);
    void deleteDoctor(int id);
}