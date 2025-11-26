package com.myapp.studentmgr;

import com.myapp.studentmgr.dao.*;
import com.myapp.studentmgr.model.*;
import com.myapp.studentmgr.service.ReportService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDao studentDao = new StudentDao();
    private static final CourseDao courseDao = new CourseDao();
    private static final EnrollmentDao enrollmentDao = new EnrollmentDao();
    private static final AttendanceDao attendanceDao = new AttendanceDao();
    private static final MarksDao marksDao = new MarksDao();
    private static final ReportService reportService = new ReportService();

    public static void main(String[] args) {
        System.out.println("Student Course & Attendance Manager");
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": createStudent(); break;
                    case "2": listStudents(); break;
                    case "3": createCourse(); break;
                    case "4": listCourses(); break;
                    case "5": enrollStudent(); break;
                    case "6": recordAttendance(); break;
                    case "7": addMark(); break;
                    case "8": showReport(); break;
                    case "0": System.out.println("Exiting."); return;
                    default: System.out.println("Unknown option.");
                }
            } catch (SQLException ex) {
                System.err.println("DB error: " + ex.getMessage());
            } catch (Exception ex) {
                System.err.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nMenu:");
        System.out.println("1) Add Student");
        System.out.println("2) List Students");
        System.out.println("3) Add Course");
        System.out.println("4) List Courses");
        System.out.println("5) Enroll Student in Course");
        System.out.println("6) Record Attendance");
        System.out.println("7) Add Mark");
        System.out.println("8) Student-Course Report");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    private static void createStudent() throws SQLException {
        System.out.print("First name: "); String fn = scanner.nextLine().trim();
        System.out.print("Last name: "); String ln = scanner.nextLine().trim();
        System.out.print("DOB (yyyy-mm-dd) or blank: "); String dobStr = scanner.nextLine().trim();
        LocalDate dob = dobStr.isEmpty() ? null : LocalDate.parse(dobStr);
        System.out.print("Email: "); String email = scanner.nextLine().trim();
        System.out.print("Phone: "); String phone = scanner.nextLine().trim();
        Student s = new Student(fn, ln, dob, email, phone);
        int id = studentDao.create(s);
        System.out.println("Student created with ID: " + id);
    }

    private static void listStudents() throws SQLException {
        List<Student> list = studentDao.listAll();
        System.out.println("Students:");
        for (Student s : list) {
            System.out.printf("%d: %s %s | %s | %s\n", s.getStudentId(), s.getFirstName(), s.getLastName(),
                    s.getEmail(), s.getPhone());
        }
    }

    private static void createCourse() throws SQLException {
        System.out.print("Code: "); String code = scanner.nextLine().trim();
        System.out.print("Title: "); String title = scanner.nextLine().trim();
        System.out.print("Credits (int): "); int credits = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Description: "); String desc = scanner.nextLine().trim();
        Course c = new Course(code, title, credits, desc);
        int id = courseDao.create(c);
        System.out.println("Course created with ID: " + id);
    }

    private static void listCourses() throws SQLException {
        List<Course> list = courseDao.listAll();
        System.out.println("Courses:");
        for (Course c : list) {
            System.out.printf("%d: %s - %s (%d credits)\n", c.getCourseId(), c.getCode(), c.getTitle(), c.getCredits());
        }
    }

    private static void enrollStudent() throws SQLException {
        System.out.print("Student ID: "); int sid = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Course ID: "); int cid = Integer.parseInt(scanner.nextLine().trim());
        int eid = enrollmentDao.enroll(sid, cid);
        if (eid > 0) System.out.println("Enrollment created: " + eid);
        else System.out.println("Failed to enroll (maybe already enrolled).");
    }

    private static void recordAttendance() throws SQLException {
        System.out.print("Enrollment ID: "); int eid = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Date (yyyy-mm-dd): "); LocalDate d = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("Status (P/A): "); char st = scanner.nextLine().trim().toUpperCase().charAt(0);
        boolean ok = attendanceDao.recordAttendance(eid, d, st);
        System.out.println(ok ? "Recorded." : "Failed.");
    }

    private static void addMark() throws SQLException {
        System.out.print("Enrollment ID: "); int eid = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Assessment name: "); String an = scanner.nextLine().trim();
        System.out.print("Score: "); double score = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Max score: "); double max = Double.parseDouble(scanner.nextLine().trim());
        int id = marksDao.addMark(eid, an, score, max);
        System.out.println("Mark id: " + id);
    }

    private static void showReport() throws SQLException {
        System.out.print("Student ID: "); int sid = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Course ID: "); int cid = Integer.parseInt(scanner.nextLine().trim());
        Double att = reportService.attendancePercent(sid, cid);
        Double avg = reportService.averageMarks(sid, cid);
        System.out.println("Report for student " + sid + " in course " + cid + ":");
        System.out.println("Attendance %: " + (att == null ? "No records" : String.format("%.2f%%", att)));
        System.out.println("Average marks %: " + (avg == null ? "No marks" : String.format("%.2f%%", avg)));
    }
}
