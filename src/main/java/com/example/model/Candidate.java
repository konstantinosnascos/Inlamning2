package com.example.model;

public class Candidate {
    private String firstName;
    private String lastName;
    private int age;
    private String industry;
    private double experienceYears;

    public Candidate(String firstName, String lastName, int age, String industry, double experienceYears) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.industry = industry;
        this.experienceYears = experienceYears;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public double getExperienceYears() { return experienceYears; }
    public void setExperienceYears(double experienceYears) { this.experienceYears = experienceYears; }

    @Override
    public String toString() {
        return "Candidate{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", industry='" + industry + '\'' +
                ", experienceYears=" + experienceYears +
                '}';
    }
}