package com.example.LearningRestAPI.service.impl;

import com.example.LearningRestAPI.dto.AddStudentRequestDto;
import com.example.LearningRestAPI.dto.StudentDto;
import com.example.LearningRestAPI.entity.Student;
import com.example.LearningRestAPI.repository.StudentRepository;
import com.example.LearningRestAPI.service.StudentService;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PatchMapping;

import java.util.List;
import java.util.Map;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public StudentServiceImpl(StudentRepository studentRepository, ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<StudentDto> grtAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto grtAllStudentsById() {
        return null;
    }

    @Override
    public StudentDto grtAllStudentsById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with Id: " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {

        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student student = studentRepository.save(newStudent);

        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exist by id:"+id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDtoDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with Id: " + id));

        modelMapper.map(addStudentRequestDtoDto,student);

        student=studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with Id: " + id));
        updates.forEach((field, value)->{
            switch (field){
                case "name": student.setName((String) value); break;
                case "email": student.setEmail((String) value); break;

                default:
                    throw new IllegalArgumentException("Field is not supported");

            }
        });
        Student savestudent=studentRepository.save(student);
        return modelMapper.map(savestudent, StudentDto.class);
    }


}
