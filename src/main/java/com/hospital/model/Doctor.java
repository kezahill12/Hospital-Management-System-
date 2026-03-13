package com.hospital.model;

public class Doctor {

    private int id;
    private String firstName;
    private String lastName;
    private String specialty;
    private int phoneNumber;
    private String email;

    public Doctor(){}

    public Doctor(String firstName,String lastName,String specialty,int phoneNumber,String email){

        this.firstName=firstName;
        this.lastName=lastName;
        this.specialty=specialty;
        this.phoneNumber=phoneNumber;
        this.email=email;
    }

    public String getFirstName(){return firstName;}
    public String getLastName(){return lastName;}
    public String getSpecialty(){return specialty;}
    public int getPhoneNumber(){return phoneNumber;}
    public String getEmail(){return email;}
}