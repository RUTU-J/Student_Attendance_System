package com.example.studnetattendance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studnetattendance.entity.AttendanceRecord;

public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, Long> {

    List<AttendanceRecord> findByStudentId(Long studentId);

    List<AttendanceRecord> findBySubjectId(Long subjectId);

}