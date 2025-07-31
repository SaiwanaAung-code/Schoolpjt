package com.example.schoolproject.service;

import com.example.schoolproject.dto.GradeDto;
import com.example.schoolproject.dto.StudentDto;
import com.example.schoolproject.dto.input.StudentInput;
import com.example.schoolproject.model.Grade;
import com.example.schoolproject.model.Student;
import com.example.schoolproject.repository.GradeRepository;
import com.example.schoolproject.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private GradeRepository gradeRepository;

    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public StudentDto getStudentById(Integer id) {
        Student student = studentRepository.findById(id).orElse(null);
        return student != null ? toDto(student) : null;
    }

    public StudentDto createStudent(StudentInput input) {
        Grade grade = gradeRepository.findById(input.getGradeId()).orElse(null);
        if (grade == null) return null;

        Student student = new Student();
        student.setName(input.getName());
        student.setGender(input.getGender());
        student.setEmail(input.getEmail());
        student.setAddress(input.getAddress());
        student.setGrade(grade);

        student = studentRepository.save(student);
        return toDto(student);
    }

    public StudentDto updateStudent(Integer id, StudentInput input) {
        Student student = studentRepository.findById(id).orElse(null);
        Grade grade = gradeRepository.findById(input.getGradeId()).orElse(null);

        if (student != null && grade != null) {
            student.setName(input.getName());
            student.setGender(input.getGender());
            student.setEmail(input.getEmail());
            student.setAddress(input.getAddress());
            student.setGrade(grade);
            student = studentRepository.save(student);
            return toDto(student);
        }
        return null;
    }

    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

    private StudentDto toDto(Student student) {
        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setGender(student.getGender());
        dto.setEmail(student.getEmail());
        dto.setAddress(student.getAddress());

        GradeDto gradeDto = new GradeDto();
        gradeDto.setId(student.getGrade().getId());
        gradeDto.setName(student.getGrade().getName());
        gradeDto.setStatus(student.getGrade().getStatus());

        dto.setGrade(gradeDto);
        return dto;
    }
}