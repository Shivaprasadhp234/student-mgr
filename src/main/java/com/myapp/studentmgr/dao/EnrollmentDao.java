package com.myapp.studentmgr.dao;
import com.myapp.studentmgr.db.DbUtil;
import com.myapp.studentmgr.model.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDao {
    public int enroll(int studentId, int courseId) throws SQLException {
        String sql = "INSERT INTO enrollments(student_id, course_id) VALUES (?, ?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public List<Enrollment> listByCourse(int courseId) throws SQLException {
        String sql = "SELECT enrollment_id, student_id, course_id, enroll_date FROM enrollments WHERE course_id = ?";
        List<Enrollment> list = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Enrollment e = new Enrollment();
                    e.setEnrollmentId(rs.getInt("enrollment_id"));
                    e.setStudentId(rs.getInt("student_id"));
                    e.setCourseId(rs.getInt("course_id"));
                    Date d = rs.getDate("enroll_date");
                    if (d != null) e.setEnrollDate(d.toLocalDate());
                    list.add(e);
                }
            }
        }
        return list;
    }

    public Enrollment findByStudentAndCourse(int studentId, int courseId) throws SQLException {
        String sql = "SELECT enrollment_id, student_id, course_id, enroll_date FROM enrollments WHERE student_id=? AND course_id=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Enrollment e = new Enrollment();
                    e.setEnrollmentId(rs.getInt("enrollment_id"));
                    e.setStudentId(rs.getInt("student_id"));
                    e.setCourseId(rs.getInt("course_id"));
                    Date d = rs.getDate("enroll_date");
                    if (d != null) e.setEnrollDate(d.toLocalDate());
                    return e;
                }
            }
        }
        return null;
    }
}

