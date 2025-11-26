package com.myapp.studentmgr.model;
import java.time.LocalDate;

public class Attendance {
    private int attendanceId;
    private int enrollmentId;
    private LocalDate attendanceDate;
    private char status; // 'P' or 'A'

    // getters/setters
    public int getAttendanceId() { return attendanceId; }
    public void setAttendanceId(int attendanceId) { this.attendanceId = attendanceId; }
    public int getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(int enrollmentId) { this.enrollmentId = enrollmentId; }
    public LocalDate getAttendanceDate() { return attendanceDate; }
    public void setAttendanceDate(LocalDate attendanceDate) { this.attendanceDate = attendanceDate; }
    public char getStatus() { return status; }
    public void setStatus(char status) { this.status = status; }
}
