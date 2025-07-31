package com.example.schoolproject.controller;

import com.example.schoolproject.dto.GradeDto;
import com.example.schoolproject.dto.input.GradeInput;
import com.example.schoolproject.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    @GetMapping
    public List<GradeDto> getAllGrades() {
        return gradeService.getAllGrades();
    }

    @GetMapping("/{id}")
    public GradeDto getGradeById(@PathVariable Integer id) {
        return gradeService.getGradeById(id);
    }

    @PostMapping
    public GradeDto createGrade(@RequestBody GradeInput input) {
        return gradeService.createGrade(input);
    }

    @PutMapping("/{id}")
    public GradeDto updateGrade(@PathVariable Integer id, @RequestBody GradeInput input) {
        return gradeService.updateGrade(id, input);
    }

    @DeleteMapping("/{id}")
    public void deleteGrade(@PathVariable Integer id) {
        gradeService.deleteGrade(id);
    }
}