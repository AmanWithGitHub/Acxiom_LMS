package lms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddUserForm extends JFrame {

    JTextField nameField, emailField, phoneField, courseField, branchField;

    public AddUserForm() {
        setTitle("Add User");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 30, 100, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 30, 180, 30);
        add(nameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 80, 100, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150, 80, 180, 30);
        add(emailField);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(50, 130, 100, 30);
        add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(150, 130, 180, 30);
        add(phoneField);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(50, 180, 100, 30);
        add(courseLabel);

        courseField = new JTextField();
        courseField.setBounds(150, 180, 180, 30);
        add(courseField);

        JLabel branchLabel = new JLabel("Branch:");
        branchLabel.setBounds(50, 230, 100, 30);
        add(branchLabel);

        branchField = new JTextField();
        branchField.setBounds(150, 230, 180, 30);
        add(branchField);

        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(150, 280, 100, 30);
        add(submitButton);

        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addUserToDatabase();
            }
        });

        JButton backButton = new JButton("Back");
        backButton.setBounds(260, 280, 80, 30);
        add(backButton);

        backButton.addActionListener(e -> {
            setVisible(false);
            new ViewUsers(); // Go back to ViewUsers
        });

        setVisible(true);
    }

    private void addUserToDatabase() {
        String name = nameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String course = courseField.getText();
        String branch = branchField.getText();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || course.isEmpty() || branch.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            Conn con = new Conn();
            String query = "INSERT INTO users (name, email, phone, course, branch) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = con.c.prepareStatement(query);

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            pstmt.setString(4, course);
            pstmt.setString(5, branch);

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "User added successfully!");

            setVisible(false);
            new ViewUsers(); // After adding, go back to ViewUsers
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding user!");
        }
    }

    public static void main(String[] args) {
        new AddUserForm();
    }
}
