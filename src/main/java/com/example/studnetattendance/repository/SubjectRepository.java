package com.example.studnetattendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studnetattendance.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

}