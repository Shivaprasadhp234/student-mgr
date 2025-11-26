package com.myapp.studentmgr.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtil {

    // 🔹 EDIT THESE 3 VALUES FOR YOUR SYSTEM
    private static final String URL =
            "jdbc:mysql://localhost:3306/student_mgr?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";   // your MySQL username
    private static final String PASS = "shivu@2304"; // your MySQL password

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC driver not found on classpath.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
