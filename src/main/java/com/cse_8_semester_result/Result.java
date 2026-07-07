package com.cse_8_semester_result;

import jakarta.persistence.*;

@Entity
public class Result {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @Column(name = "roll", unique = true)
    private String roll;
    private String gender;
    private float cgpa;

    public Result() {
        // Required by Hibernate
    }

    public Result(String name, String roll, String gender, float cgpa) {

        this.name = name;

        this.roll = roll;
        this.gender = gender;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRoll() {
        return roll;
    }

    public void setRoll(String roll) {
        this.roll = roll;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public float getCgpa() {
        return cgpa;
    }

    public void setCgpa(float cgpa) {
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "Result[" +
                ", name='" + name + '\'' +
                ", roll='" + roll + '\'' +
                ", gender='" + gender + '\'' +
                ", cgpa=" + cgpa +
                ']';
    }
}
