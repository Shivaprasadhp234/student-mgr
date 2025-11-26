package com.myapp.studentmgr;

import com.myapp.studentmgr.db.DbUtil;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        try (Connection conn = DbUtil.getConnection()) {
            System.out.println("✅ JDBC connected successfully!");
        } catch (SQLException e) {
            System.out.println("❌ JDBC connection FAILED");
            e.printStackTrace();
        }
    }
}
