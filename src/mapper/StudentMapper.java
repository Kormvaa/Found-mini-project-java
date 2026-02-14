package mapper;

import dto.StudentRequestDto;
import dto.StudentResponseDto;
import dto.StudentUpdateDto;
import model.Student;

public class StudentMapper {

    public Student fromStudentRequestDto(StudentRequestDto requestDto) {

        return new Student(requestDto.fullName(),

                Student.Gender.valueOf(requestDto.gender().toUpperCase()),

                requestDto.dob()
        );
    }

    public StudentResponseDto toStudentResponseDto(Student student) {

        return StudentResponseDto.builder()

                .id(student.getId())

                .fullName(student.getFullName())

                .gender(student.getGender().toString())

                .dob(student.getDob())

                .build();
    }

    public void updateStudentFromDto(Student student, StudentUpdateDto dto) {

        if (dto.fullName() != null) student.setFullName(dto.fullName());

        if (dto.gender() != null) student.setGender(Student.Gender.valueOf(dto.gender().toUpperCase()));

        if (dto.dob() != null) student.setDob(dto.dob());
    }
}