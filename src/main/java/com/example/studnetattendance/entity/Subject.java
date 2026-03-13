package com.example.studnetattendance.entity;

import java.util.List;

import com.example.studnetattendance.entity.AttendanceRecord;
import jakarta.persistence.*;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subjectName;
    private String subjectCode;

    @OneToMany(mappedBy = "subject")
    @JsonIgnore
    private List<AttendanceRecord> attendanceRecords;
}