package model.service;

import dto.StudentRequestDto;
import dto.StudentResponseDto;
import exception.StudentException;
import mapper.StudentMapper;
import dao.StudentDao;
import dto.StudentUpdateDto;
import model.Student;

import java.time.LocalDate;
import java.util.List;

public class StudentServiceImpl implements StudentService {

    private final StudentDao studentDao;

    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentDao studentDao, StudentMapper studentMapper) {

        this.studentDao = studentDao;

        this.studentMapper = studentMapper;

    }

    @Override
    public StudentResponseDto createStudent(StudentRequestDto requestDto) {

        if (requestDto.dob().isAfter(LocalDate.now().minusYears(4))) {

            throw new StudentException("Student must be at least 4 years old");
        }
        if (!requestDto.gender().equalsIgnoreCase("MALE") &&

                !requestDto.gender().equalsIgnoreCase("FEMALE")) {

            throw new StudentException("Invalid gender");
        }
        if (requestDto.fullName().isBlank()) {

            throw new StudentException("Full name cannot be empty");
        }
        Student student = studentMapper.fromStudentRequestDto(requestDto);

        Student saved = studentDao.save(student);

        return studentMapper.toStudentResponseDto(saved);

    }

    @Override
    public List<StudentResponseDto> getAllStudents(int offset, int limit) {

        return studentDao.getAll()

                .stream()

                .skip(offset)

                .limit(limit)

                .map(studentMapper::toStudentResponseDto)

                .toList();

    }

    @Override
    public boolean deleteId(Long id) {

        boolean removed = studentDao.deleteById(id);

        if (!removed) throw new StudentException("Student not found");

        return true;

    }

    @Override
    public StudentResponseDto updateById(Long id, StudentUpdateDto dto) {

        Student existing = studentDao.getById(id);

        if (existing == null) {

            throw new StudentException("Student with id " + id + " not found");

        }

        studentMapper.updateStudentFromDto(existing, dto);

        Student saved = studentDao.updateById(id, existing);

        return studentMapper.toStudentResponseDto(saved);

    }

    @Override
    public List<StudentResponseDto> searchByName(String name) {

        return studentDao.searchByName(name)

                .stream()

                .map(studentMapper::toStudentResponseDto)

                .toList();

    }
}