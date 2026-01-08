package com.csp.cod.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.csp.cod.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}

