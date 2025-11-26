/*package com.myapp.studentmgr.gui;

import com.myapp.studentmgr.dao.StudentDao;
import com.myapp.studentmgr.model.Student;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;

public class StudentManagerGUI extends JFrame {

    private final StudentDao studentDao = new StudentDao();

    // form fields
    private final JTextField firstNameField = new JTextField(15);
    private final JTextField lastNameField = new JTextField(15);
    private final JTextField dobField = new JTextField(10);   // yyyy-mm-dd or empty
    private final JTextField emailField = new JTextField(20);
    private final JTextField phoneField = new JTextField(15);

    // output area
    private final JTextArea outputArea = new JTextArea(10, 50);

    public StudentManagerGUI() {
        setTitle("Student Manager (Simple GUI)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null); // center on screen

        // --- form panel (top) ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("First name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(firstNameField, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Last name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(lastNameField, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("DOB (yyyy-mm-dd or blank):"), gbc);
        gbc.gridx = 1;
        formPanel.add(dobField, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);

        // buttons
        JButton addButton = new JButton("Add Student");
        JButton listButton = new JButton("List Students");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(listButton);

        // output area
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        // layout frame
        setLayout(new BorderLayout());
        add(formPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // button actions
        addButton.addActionListener(e -> addStudent());
        listButton.addActionListener(e -> listStudents());
    }

    private void addStudent() {
        String fn = firstNameField.getText().trim();
        String ln = lastNameField.getText().trim();
        String dobText = dobField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (fn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "First name is required.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDate dob = null;
        if (!dobText.isEmpty()) {
            try {
                dob = LocalDate.parse(dobText);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "DOB must be in format yyyy-mm-dd",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        Student s = new Student(fn, ln, dob, email, phone);
        try {
            int id = studentDao.create(s);
            JOptionPane.showMessageDialog(this,
                    "Student added with ID: " + id,
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error adding student: " + ex.getMessage(),
                    "DB Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void listStudents() {
        try {
            var list = studentDao.listAll();
            StringBuilder sb = new StringBuilder();
            sb.append("ID\tName\tEmail\tPhone\n");
            sb.append("----------------------------------------------\n");
            for (Student s : list) {
                sb.append(s.getStudentId())
                        .append("\t")
                        .append(s.getFirstName()).append(" ").append(s.getLastName())
                        .append("\t")
                        .append(s.getEmail() == null ? "" : s.getEmail())
                        .append("\t")
                        .append(s.getPhone() == null ? "" : s.getPhone())
                        .append("\n");
            }
            outputArea.setText(sb.toString());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error loading students: " + ex.getMessage(),
                    "DB Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void clearForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        dobField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentManagerGUI gui = new StudentManagerGUI();
            gui.setVisible(true);
        });
    }
}
*/