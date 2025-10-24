package com.example.dao;

import com.example.Student;

import java.sql.SQLException;
import java.util.List;

public interface DAO {

    public boolean addStudent(Student student);
    public List<Student> getStudents();

    public boolean updateStudent(Student student);

    public Student[] getAllStudents();

}
