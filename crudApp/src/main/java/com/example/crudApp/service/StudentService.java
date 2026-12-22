package com.example.crudApp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.crudApp.model.Student;

@Component
public class StudentService {

    private List<Student> students = new ArrayList<>();

    private long idCounter = 1;

    // CREATE STUDENT
    public Student addStudent(Student student) {
        student.setId(idCounter++);
        students.add(student);
        return student;
    }

    // GET ALL STUDENTS
    public List<Student> getAllStudents() {
        return students;
    }

    // GET STUDENT BY ID
    public Student getStudentById(Long id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }

    // UPDATE STUDENT
    public Student updateStudent(Long id, Student updatedStudent) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                student.setName(updatedStudent.getName());
                student.setEmail(updatedStudent.getEmail());
                return student;
            }
        }
        return null;
    }

    // DELETE STUDENT
    public boolean deleteStudent(Long id) {
        return students.removeIf(
            student -> student.getId().equals(id)
        );
    }
}