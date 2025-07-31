package com.example.schoolproject.service;

import com.example.schoolproject.dto.GradeDto;
import com.example.schoolproject.dto.input.GradeInput;
import com.example.schoolproject.model.Grade;
import com.example.schoolproject.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    public List<GradeDto> getAllGrades() {
        return gradeRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public GradeDto getGradeById(Integer id) {
        Grade grade = gradeRepository.findById(id).orElse(null);
        return grade != null ? toDto(grade) : null;
    }

    public GradeDto createGrade(GradeInput input) {
        Grade grade = new Grade();
        grade.setName(input.getName());
        grade.setStatus(input.getStatus());
        grade = gradeRepository.save(grade);
        return toDto(grade);
    }

    public GradeDto updateGrade(Integer id, GradeInput input) {
        Grade grade = gradeRepository.findById(id).orElse(null);
        if (grade != null) {
            grade.setName(input.getName());
            grade.setStatus(input.getStatus());
            grade = gradeRepository.save(grade);
            return toDto(grade);
        }
        return null;
    }

    public void deleteGrade(Integer id) {
        gradeRepository.deleteById(id);
    }

    private GradeDto toDto(Grade grade) {
        GradeDto dto = new GradeDto();
        dto.setId(grade.getId());
        dto.setName(grade.getName());
        dto.setStatus(grade.getStatus());
        return dto;
    }
}