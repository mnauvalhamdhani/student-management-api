package com.example.studentapi.repository;

import com.example.studentapi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Cari berdasarkan email
    Optional<Student> findByEmail(String email);

    // Cari berdasarkan jurusan
    List<Student> findByMajor(String major);

    // Cari berdasarkan nama (partial match, case insensitive)
    List<Student> findByNameContainingIgnoreCase(String name);
}
