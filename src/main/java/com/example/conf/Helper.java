package com.example.conf;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.lang.IO.println;

public class Helper {
    static {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
           println("not found oracle.jdbc.OracleDriver "+e.getMessage());
        }
    }
    public static Connection makeCon() throws SQLException {
        return  DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:FREE","c##scott","tiger");
    }
}
