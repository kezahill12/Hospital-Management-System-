package com.hospital.databaseConnection;

import java.sql.Connection;
import java.sql.Statement;

public class SetUp {

    public static void createTable() {

        try {

            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();

            String doctors = """
            CREATE TABLE IF NOT EXISTS doctors(
            id SERIAL PRIMARY KEY,
            first_name VARCHAR(100),
            last_name VARCHAR(100),
            specialty VARCHAR(100),
            phone_number INT,
            email VARCHAR(100) UNIQUE,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            );
            """;

            String patients = """
            CREATE TABLE IF NOT EXISTS patients(
            id SERIAL PRIMARY KEY,
            first_name VARCHAR(100),
            last_name VARCHAR(100),
            date_of_birth DATE,
            gender VARCHAR(50),
            phone_number INT,
            email VARCHAR(100) UNIQUE,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            );
            """;

            String appointments = """
            CREATE TABLE IF NOT EXISTS appointments(
            id SERIAL PRIMARY KEY,
            appointment_date DATE,
            status VARCHAR(100),
            doctor_id INT REFERENCES doctors(id),
            patient_id INT REFERENCES patients(id)
            );
            """;

            String medicalrecords = """
            CREATE TABLE IF NOT EXISTS medical_records(
            id SERIAL PRIMARY KEY,
            diagnosis TEXT,
            treatment TEXT,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
            patient_id INT REFERENCES patients(id),
            doctor_id INT REFERENCES doctors(id)
            );
            """;

            stmt.executeUpdate(doctors);
            stmt.executeUpdate(patients);
            stmt.executeUpdate(appointments);
            stmt.executeUpdate(medicalrecords);

            System.out.println("Tables successfully created");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}