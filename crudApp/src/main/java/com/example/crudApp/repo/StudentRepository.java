package com.example.crudApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.crudApp.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
