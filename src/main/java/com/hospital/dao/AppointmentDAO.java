package com.hospital.dao;

import com.hospital.model.Appointment;

public interface AppointmentDAO {
    void addAppointment(Appointment appointment);
    void updateAppointmentStatus(int id, String status);
    void deleteAppointment(int id);
}