package com.college.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id;
    private String name;
    private String gender;

    // Autowired — Spring automatically injects Certification object
    @Autowired
    private Certification certification;

    // Default constructor
    public Student() {
        this.id = 501;
        this.name = "Ravi Kumar";
        this.gender = "Male";
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public Certification getCertification() { return certification; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setGender(String gender) { this.gender = gender; }

    @Autowired  // Setter Injection using @Autowired
    public void setCertification(Certification certification) {
        System.out.println("@Autowired Setter Injection called!");
        this.certification = certification;
    }

    @Override
    public String toString() {
        return "\n--- Student Details ---" +
               "\nID:          " + id +
               "\nName:        " + name +
               "\nGender:      " + gender +
               "\nCertification: " + certification;
    }
}