package com.hospital.main;

import com.hospital.databaseConnection.SetUp;
import com.hospital.daoimpl.DoctorDAOImpl;
import com.hospital.daoimpl.PatientDAOImpl;
import com.hospital.model.Doctor;
import com.hospital.model.Patient;

public class MainApp {

    public static void main(String[] args) {

        SetUp.createTable();

        DoctorDAOImpl doctorDAO=new DoctorDAOImpl();
        PatientDAOImpl patientDAO=new PatientDAOImpl();

        Doctor doctor=new Doctor("John","Smith","Cardiology",123456,"john@hospital.com");
        Patient patient=new Patient("Michael","Johnson","Male",987654,"michael@email.com");

        doctorDAO.addDoctor(doctor);
        patientDAO.addPatient(patient);

        System.out.println("Hospital Management System Running");

    }
}