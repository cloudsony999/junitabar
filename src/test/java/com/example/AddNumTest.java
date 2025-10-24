package com.example;

import com.example.dao.DAO;
import com.example.dao.impl.DAOImpl;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AddNumTest {

    @Test
    void sumTest() {
        IO.println("I am Testing.....");
        AddNum addNum = new AddNum();
        int s=addNum.sum(10,20);
        assertEquals(30,s);
    }
    @Test
    void factTest()
    {
        assertEquals(120,new AddNum().factorial(5));
    }

    @Test
    void test1()
    {
        assertFalse(100>500);
    }

    @Test
    void dbinsert()
    {
        DAO dao = new DAOImpl();
       assertTrue(dao.addStudent(new Student(10,"ADWYA")));
    }

    @Test
    void dbSelect()
    {
        DAO dao = new DAOImpl();
      List<Student> lst=dao.getStudents();
      //assertEquals(14,lst.size());
      assertEquals(lst.getFirst().getName(),"SMITH");
    }

    @Test
    void dbUpdate()
    {
       // DAO dao = new DAOImpl();
        assertTrue(new DAOImpl().updateStudent(new Student(7499,"amitava")));
    }

    @Test
    void dbArray()
    {
         DAO dao = new DAOImpl();
        Student[]p=dao.getAllStudents();
        assertEquals(p[2].getName(),"WARD");
    }
}