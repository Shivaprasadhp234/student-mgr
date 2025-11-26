package com.myapp.studentmgr.model;
import java.time.LocalDate;

public class Mark {
    private int markId;
    private int enrollmentId;
    private String assessment;
    private double score;
    private double maxScore;
    private LocalDate dateRecorded;

    // getters/setters
    public int getMarkId() { return markId; }
    public void setMarkId(int markId) { this.markId = markId; }
    public int getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(int enrollmentId) { this.enrollmentId = enrollmentId; }
    public String getAssessment() { return assessment; }
    public void setAssessment(String assessment) { this.assessment = assessment; }
    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }
    public double getMaxScore() { return maxScore; }
    public void setMaxScore(double maxScore) { this.maxScore = maxScore; }
    public LocalDate getDateRecorded() { return dateRecorded; }
    public void setDateRecorded(LocalDate dateRecorded) { this.dateRecorded = dateRecorded; }
}

