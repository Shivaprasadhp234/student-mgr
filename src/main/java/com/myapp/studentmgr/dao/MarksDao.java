package com.myapp.studentmgr.dao;

import com.myapp.studentmgr.db.DbUtil;

import java.sql.*;

public class MarksDao {

    public int addMark(int enrollmentId, String assessment, double score, double maxScore) throws SQLException {
        String sql = "INSERT INTO marks(enrollment_id, assessment, score, max_score) VALUES (?, ?, ?, ?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, enrollmentId);
            ps.setString(2, assessment);
            ps.setDouble(3, score);
            ps.setDouble(4, maxScore);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }
}
