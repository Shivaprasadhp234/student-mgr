package com.myapp.studentmgr.dao;

import com.myapp.studentmgr.db.DbUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class AttendanceDao {

    // Insert or update attendance for an enrollment and date
    public boolean recordAttendance(int enrollmentId, LocalDate date, char status) throws SQLException {
        String sql = "INSERT INTO attendance(enrollment_id, attendance_date, status) VALUES (?, ?, ?)" +
                " ON DUPLICATE KEY UPDATE status = VALUES(status)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, enrollmentId);
            ps.setDate(2, Date.valueOf(date));
            ps.setString(3, String.valueOf(status));
            return ps.executeUpdate() > 0;
        }
    }
}
