package dao;

import model.Student;

import java.util.List;

public interface StudentDao {

    Student save(Student student);

    List<Student> getAll();

    boolean deleteById(Long id);

    Student updateById(Long id, Student student);

    Student getById(Long id);

    List<Student> searchByName(String name);

}