package com.example.Crud.App.model;

import jakarta.persistence.*;

@Entity
@Table(name = "teachers")
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // primary key

    private String teacherName;
    private String teacherSalary;
    private String teacherGender;        // unique teacher code/id
    private String teacherSubject;
    private String teacherClass;

    public Teacher() {}

    public Teacher(String teacherName, String teacherSalary, String teacherGender,
                   String teacherSubject, String teacherClass) {
        this.teacherName = teacherName;
        this.teacherSalary = teacherSalary;
        this.teacherGender = teacherGender;
        this.teacherSubject = teacherSubject;
        this.teacherClass = teacherClass;
    }

    // GETTERS & SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getTeacherSalary() {
        return teacherSalary;
    }

    public void setTeacherSalary(String teacherSalary) {
        this.teacherSalary = teacherSalary;
    }

    public String getTeacherGender() {
        return teacherGender;
    }

    public void setTeacherGender(String teacherGender) {
        this.teacherGender = teacherGender;
    }

    public String getTeacherSubject() {
        return teacherSubject;
    }

    public void setTeacherSubject(String teacherSubject) {
        this.teacherSubject = teacherSubject;
    }

    public String getTeacherClass() {
        return teacherClass;
    }

    public void setTeacherClass(String teacherClass) {
        this.teacherClass = teacherClass;
    }
}

