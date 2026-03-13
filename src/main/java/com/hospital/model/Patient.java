package com.hospital.model;

public class Patient {

    private int id;
    private String firstName;
    private String lastName;
    private String gender;
    private int phoneNumber;
    private String email;

    public Patient(){}

    public Patient(String firstName,String lastName,String gender,int phoneNumber,String email){

        this.firstName=firstName;
        this.lastName=lastName;
        this.gender=gender;
        this.phoneNumber=phoneNumber;
        this.email=email;
    }

    public String getFirstName(){return firstName;}
    public String getLastName(){return lastName;}
    public String getGender(){return gender;}
    public int getPhoneNumber(){return phoneNumber;}
    public String getEmail(){return email;}
}