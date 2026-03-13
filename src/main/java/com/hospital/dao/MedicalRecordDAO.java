package com.hospital.dao;

import com.hospital.model.MedicalRecord;

public interface MedicalRecordDAO {
    void addMedicalRecord(MedicalRecord mr);
    void updateMedicalRecordDiagnosis(int id, String diagnosis);
    void deleteMedicalRecord(int id);
}