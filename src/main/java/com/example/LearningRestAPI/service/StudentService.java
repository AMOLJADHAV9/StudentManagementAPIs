package com.example.LearningRestAPI.service;

import com.example.LearningRestAPI.dto.AddStudentRequestDto;
import com.example.LearningRestAPI.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    static List<StudentDto> getAllStudents() {
        return List.of();
    }

    List<StudentDto> grtAllStudents();

    StudentDto grtAllStudentsById();


    StudentDto grtAllStudentsById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);


    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDtoDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}