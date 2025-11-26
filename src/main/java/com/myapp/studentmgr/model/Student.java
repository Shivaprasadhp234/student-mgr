package com.myapp.studentmgr.model;
import java.time.LocalDate;

public class Student {
    private int studentId;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private String email;
    private String phone;

    public Student() {}
    public Student(String firstName, String lastName, LocalDate dob, String email, String phone) {
        this.firstName = firstName; this.lastName = lastName; this.dob = dob; this.email = email; this.phone = phone;
    }
    // getters/setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
