package com.example.studnetattendance.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String rollNumber;
    private String email;

    @OneToMany(mappedBy = "student")
    @JsonIgnore
    private List<AttendanceRecord> attendanceRecords;
}