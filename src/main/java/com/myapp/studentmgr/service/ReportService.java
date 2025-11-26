package com.myapp.studentmgr.service;

import com.myapp.studentmgr.db.DbUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReportService {

    // attendance percent for student in course
    public Double attendancePercent(int studentId, int courseId) throws SQLException {
        String sql = "SELECT SUM(status='P') AS present, COUNT(*) AS total " +
                "FROM attendance a JOIN enrollments e ON a.enrollment_id = e.enrollment_id " +
                "WHERE e.student_id=? AND e.course_id=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int present = rs.getInt("present");
                    int total = rs.getInt("total");
                    if (total == 0) return null;
                    return (present * 100.0) / total;
                }
            }
        }
        return null;
    }

    // average marks for student in course
    public Double averageMarks(int studentId, int courseId) throws SQLException {
        String sql = "SELECT AVG(score/max_score*100) AS pct " +
                "FROM marks m JOIN enrollments e ON m.enrollment_id = e.enrollment_id " +
                "WHERE e.student_id=? AND e.course_id=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    double pct = rs.getDouble("pct");
                    if (rs.wasNull()) return null;
                    return pct;
                }
            }
        }
        return null;
    }
}
