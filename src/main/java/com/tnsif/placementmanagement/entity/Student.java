
package com.tnsif.placementmanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String course;
    private String qualification;
    private int year;
    private String hallTicketNo;
    private String college;

    // Constructors
    public Student() {}

    public Student(int id, String name, String course, String qualification, int year, String hallTicketNo, String college) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.qualification = qualification;
        this.year = year;
        this.hallTicketNo = hallTicketNo;
        this.college = college;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getHallTicketNo() { return hallTicketNo; }
    public void setHallTicketNo(String hallTicketNo) { this.hallTicketNo = hallTicketNo; }

    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }
}
