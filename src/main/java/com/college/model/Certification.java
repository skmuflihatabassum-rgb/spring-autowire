package com.college.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    // Default constructor — Spring uses this to create the bean
    public Certification() {
        this.id = 1001;
        this.name = "AWS Certified Developer";
        this.dateOfCompletion = "2024-12-15";
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDateOfCompletion() { return dateOfCompletion; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDateOfCompletion(String dateOfCompletion) {
        this.dateOfCompletion = dateOfCompletion;
    }

    @Override
    public String toString() {
        return "Certification{id=" + id + ", name='" + name +
               "', dateOfCompletion='" + dateOfCompletion + "'}";
    }
}