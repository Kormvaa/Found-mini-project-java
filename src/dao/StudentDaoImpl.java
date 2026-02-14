package dao;

import db.StudentDb;
import model.Student;

import java.util.List;

public class StudentDaoImpl implements StudentDao{

    private final StudentDb studentDb;

    public StudentDaoImpl(StudentDb studentDb){

        this.studentDb=studentDb;
    }

    @Override
    public Student save(Student student) {

        studentDb.getStudentList().add(student);

        return student;
    }

    @Override
    public List<Student> getAll() {

        return studentDb.getStudentList();
    }

    @Override
    public boolean deleteById(Long id) {

        return studentDb.getStudentList()

                .removeIf(student -> student.getId().equals(id));
    }

    @Override
    public Student updateById(Long id, Student student) {

        List<Student> students = studentDb.getStudentList();

        for (int i = 0;i<students.size();i++){

            if(students.get(i).getId().equals(id)){

                students.set(i,student);

                return student;
            }
        }
        return null;
    }

    @Override
    public Student getById(Long id) {

        return studentDb.getStudentList()

                .stream()

                .filter(student -> student.getId().equals(id))

                .findFirst()

                .orElse(null);
    }

    @Override
    public List<Student> searchByName(String name) {

        String lowerName = name.toLowerCase();

        return studentDb.getStudentList()

                .stream()

                .filter(student -> student.getFullName().toLowerCase().contains(lowerName))

                .toList();
    }


}