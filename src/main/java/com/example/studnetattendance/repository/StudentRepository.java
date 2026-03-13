package com.example.studnetattendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studnetattendance.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}