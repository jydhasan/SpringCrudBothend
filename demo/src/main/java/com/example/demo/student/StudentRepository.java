package com.example.demo.student;

import org.springframework.data.jpa.repository.JpaRepository;

// Spring writes findAll, findById, save and deleteById for you
public interface StudentRepository extends JpaRepository<Student, Long> {
}
