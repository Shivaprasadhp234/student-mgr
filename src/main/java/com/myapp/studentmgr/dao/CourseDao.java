package com.myapp.studentmgr.dao;
import com.myapp.studentmgr.db.DbUtil;
import com.myapp.studentmgr.model.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDao {
    public int create(Course c) throws SQLException {
        String sql = "INSERT INTO courses(code,title,credits,description) VALUES (?,?,?,?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getCode());
            ps.setString(2, c.getTitle());
            ps.setInt(3, c.getCredits());
            ps.setString(4, c.getDescription());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    c.setCourseId(id);
                    return id;
                }
            }
        }
        return -1;
    }

    public List<Course> listAll() throws SQLException {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT course_id, code, title, credits, description FROM courses ORDER BY course_id";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setCode(rs.getString("code"));
                c.setTitle(rs.getString("title"));
                c.setCredits(rs.getInt("credits"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }
        }
        return list;
    }
}
