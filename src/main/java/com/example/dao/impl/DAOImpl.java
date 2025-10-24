package com.example.dao.impl;

import com.example.Student;
import com.example.conf.Helper;
import com.example.dao.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOImpl implements DAO {

    @Override
    public boolean addStudent(Student student) {
        boolean result = false;
        try(Connection con= Helper.makeCon())
        {
            PreparedStatement ps=con.prepareStatement("insert into student2 values(?,?)");
            ps.setInt(1,student.getRoll());
            ps.setString(2,student.getName());
            result=ps.executeUpdate()==1;

        }
        catch(SQLException e)
        {
           IO.println("SQL ERROR "+e.getMessage());
        }
        return result;
    }

    @Override
    public List<Student> getStudents() {
        List<Student> students = new ArrayList<>();

        try(Connection con= Helper.makeCon())
        {
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("select * from student3");
            while(rs.next())
            {
                Student student=new Student();
                student.setRoll(rs.getInt("rollno"));
                student.setName(rs.getString("name"));
                students.add(student);
            }

        }
        catch(SQLException e)
        {
            IO.println("SQL ERROR "+e.getMessage());
        }
        return students;

    }

    @Override
    public boolean updateStudent(Student student) {
        boolean result = false;
        try(Connection con= Helper.makeCon())
        {
            PreparedStatement ps=con.prepareStatement("update student3 set name=? where rollno=?");
            ps.setString(1,student.getName());
            ps.setInt(2,student.getRoll());
            result=ps.executeUpdate()>0;
            IO.println("-----------"+result);
        }
        catch(SQLException e)
        {
            IO.println("SQL ERROR "+e.getMessage());
        }
        return result;
    }

    @Override
    public Student[] getAllStudents() {
        Student[] students=new Student[14];
        try(Connection con= Helper.makeCon())
        {
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("select * from student3");
            int i=0;
            while(rs.next())
            {
                Student student=new Student();
                student.setRoll(rs.getInt("rollno"));
                student.setName(rs.getString("name"));
                students[i]=student;
                i++;
            }

        }
        catch(SQLException e)
        {
            IO.println("SQL ERROR "+e.getMessage());
        }
        return students;
    }
}


