package com.example.studnetattendance.controller;

import java.util.List;

import com.example.studnetattendance.Service.AttendanceRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.studnetattendance.entity.AttendanceRecord;

@RestController
@RequestMapping("/attendance")
public class AttendanceRecordController {

    @Autowired
    private AttendanceRecordService attendanceRecordService;

    // Mark Attendance
    @PostMapping
    public AttendanceRecord markAttendance(@RequestBody AttendanceRecord record) {
        return attendanceRecordService.markAttendance(record);
    }

    // Get All Attendance
    @GetMapping
    public List<AttendanceRecord> getAllAttendance() {
        return attendanceRecordService.getAllAttendance();
    }

    // Get Attendance by Student
    @GetMapping("/student/{studentId}")
    public List<AttendanceRecord> getAttendanceByStudent(@PathVariable Long studentId) {
        return attendanceRecordService.getAttendanceByStudent(studentId);
    }

    // Get Attendance by Subject
    @GetMapping("/subject/{subjectId}")
    public List<AttendanceRecord> getAttendanceBySubject(@PathVariable Long subjectId) {
        return attendanceRecordService.getAttendanceBySubject(subjectId);
    }
}