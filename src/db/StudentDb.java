package db;

import lombok.Getter;
import model.Student;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
public class StudentDb {

    private final List<Student> studentList;

    public StudentDb(){

        studentList = new ArrayList<>(){{

            add(new Student(
                    "Davin", Student.Gender.MALE, LocalDate.now().minusYears(19)
            ));

            add(new Student(
                    "Ratanak",Student.Gender.MALE, LocalDate.now().minusYears(20)
            ));

            add(new Student(
                    "Kormva",Student.Gender.MALE, LocalDate.now().minusYears(19)
            ));

            add(new Student(
                    "Sela",Student.Gender.MALE, LocalDate.now().minusYears(18)
            ));

            add(new Student(
                    "Minea",Student.Gender.MALE, LocalDate.now().minusYears(23)
            ));

            add(new Student(
                    "Vibol",Student.Gender.MALE, LocalDate.now().minusYears(20)
            ));

            add(new Student(
                    "Koemlay",Student.Gender.MALE, LocalDate.now().minusYears(20)
            ));

            add(new Student(
                    "Samrach",Student.Gender.MALE, LocalDate.now().minusYears(19)
            ));

            add(new Student(
                    "Borey",Student.Gender.MALE, LocalDate.now().minusYears(20)
            ));

        }};
    }

}