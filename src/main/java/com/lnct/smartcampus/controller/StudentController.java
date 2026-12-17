
package com.lnct.smartcampus.controller;

import com.lnct.smartcampus.dto.StudentRequest;
import com.lnct.smartcampus.dto.StudentResponse;
import com.lnct.smartcampus.entity.Student;
import com.lnct.smartcampus.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Convert Student Entity into StudentResponse DTO
    private StudentResponse convertToResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getEnrollmentNumber(),
                student.getDepartment(),
                student.getSemester(),
                student.getPhoneNumber());
    }

    // Register Student
    @PostMapping
    public ResponseEntity<StudentResponse> registerStudent(
            @Valid @RequestBody StudentRequest request) {

        Student student = new Student();

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setPassword(request.getPassword());
        student.setEnrollmentNumber(request.getEnrollmentNumber());
        student.setDepartment(request.getDepartment());
        student.setSemester(request.getSemester());
        student.setPhoneNumber(request.getPhoneNumber());

        Student savedStudent = studentService.registerStudent(student);

        return new ResponseEntity<>(
                convertToResponse(savedStudent),
                HttpStatus.CREATED);
    }

    // Get All Students
    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {

        List<StudentResponse> students = studentService.getAllStudents()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(students);
    }

    // Get Student By ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(
            @PathVariable Long id) {

        Student student = studentService.getStudentById(id);

        return ResponseEntity.ok(convertToResponse(student));
    }

    // Update Student
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        Student updatedStudent = studentService.updateStudent(id, student);

        return ResponseEntity.ok(
                convertToResponse(updatedStudent));
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable Long id) {

        studentService.deleteStudent(id);

        return ResponseEntity.ok(
                "Student deleted successfully!");
    }
}
