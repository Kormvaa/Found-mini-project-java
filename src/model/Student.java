package model;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Student {

    private Long id;

    private String fullName;

    private LocalDate dob;

    private Gender gender;

    private LocalDateTime createdAt;

    public Student(String fullName ,Gender gender, LocalDate dob){

        this.id = new Random().nextLong(999);

        this.fullName = fullName;

        this.gender=gender;

        this.dob=dob;

        this.createdAt = LocalDateTime.now();

    }

    public enum Gender{

        MALE,

        FEMALE
    }

}
