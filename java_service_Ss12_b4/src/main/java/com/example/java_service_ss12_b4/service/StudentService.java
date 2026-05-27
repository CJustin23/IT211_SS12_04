package com.example.java_service_ss12_b4.service;

import com.example.java_service_ss12_b4.exception.StudentNotFoundException;
import com.example.java_service_ss12_b4.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    private Long nextId = 1L;

    public StudentService() {

        students.add(new Student(
                nextId++,
                "SV001",
                "Nguyen Van A",
                "IT",
                3.5
        ));

        students.add(new Student(
                nextId++,
                "SV002",
                "Tran Thi B",
                "Business",
                3.8
        ));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {

        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException(id));
    }

    public Student addStudent(Student student) {

        student.setId(nextId++);

        students.add(student);

        return student;
    }

    public Student updateStudent(Long id, Student updatedStudent) {

        Student existingStudent = getStudentById(id);

        existingStudent.setStudentCode(updatedStudent.getStudentCode());
        existingStudent.setFullName(updatedStudent.getFullName());
        existingStudent.setMajor(updatedStudent.getMajor());
        existingStudent.setGpa(updatedStudent.getGpa());

        return existingStudent;
    }

    public void deleteStudent(Long id) {

        Student student = getStudentById(id);

        students.remove(student);
    }
}