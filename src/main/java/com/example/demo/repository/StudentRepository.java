package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByRollNo(String rollNo);
    boolean existsByAdmissionNo(String admissionNo);
    Optional<Student> findByRollNo(String rollNo);
    Optional<Student> findByAdmissionNo(String admissionNo);
}