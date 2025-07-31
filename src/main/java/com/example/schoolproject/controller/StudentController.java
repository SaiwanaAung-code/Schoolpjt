package com.example.schoolproject.controller;

import com.example.schoolproject.dto.StudentDto;
import com.example.schoolproject.dto.input.StudentInput;
import com.example.schoolproject.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<StudentDto> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDto getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    @PostMapping
    public StudentDto createStudent(@RequestBody StudentInput input) {
        return studentService.createStudent(input);
    }

    @PutMapping("/{id}")
    public StudentDto updateStudent(@PathVariable Integer id, @RequestBody StudentInput input) {
        return studentService.updateStudent(id, input);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
    }
}