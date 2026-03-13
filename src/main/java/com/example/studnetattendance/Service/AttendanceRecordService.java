package com.example.studnetattendance.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studnetattendance.entity.AttendanceRecord;
import com.example.studnetattendance.repository.AttendanceRecordRepository;

@Service
public class AttendanceRecordService {

    @Autowired
    private AttendanceRecordRepository attendanceRecordRepository;

    public AttendanceRecord markAttendance(AttendanceRecord record) {
        return attendanceRecordRepository.save(record);
    }

    public List<AttendanceRecord> getAllAttendance() {
        return attendanceRecordRepository.findAll();
    }

    public List<AttendanceRecord> getAttendanceByStudent(Long studentId) {
        return attendanceRecordRepository.findByStudentId(studentId);
    }

    public List<AttendanceRecord> getAttendanceBySubject(Long subjectId) {
        return attendanceRecordRepository.findBySubjectId(subjectId);
    }

    public void deleteAttendance(Long id) {
        attendanceRecordRepository.deleteById(id);
    }
}