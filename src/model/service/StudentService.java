package model.service;

import dto.StudentRequestDto;
import dto.StudentResponseDto;
import dto.StudentUpdateDto;
import model.Student;

import java.util.List;

public interface StudentService {

    StudentResponseDto createStudent(StudentRequestDto requestDto);

    List<StudentResponseDto> getAllStudents(int offset,int limit); //int off set (pagination)

    boolean deleteId(Long id);

    StudentResponseDto updateById(Long id, StudentUpdateDto student);

    List<StudentResponseDto> searchByName(String name);

}