package lms;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class IssueBook extends JFrame implements ActionListener {

    // UI components
    private JLabel lblBook, lblRoll, lblStudentName, lblIssueDate, lblReturnDate;
    private JTextField tfBookName, tfRoll, tfStudentName;
    private JDateChooser issueDateChooser, returnDateChooser;
    private JButton issueBtn, backBtn;

    public IssueBook() {
        setTitle("Issue Book");
        setSize(800, 600);
        setLocation(350, 50);
        setLayout(null);

        // Heading
        JLabel heading = new JLabel("Issue Book");
        heading.setBounds(300, 20, 200, 30);
        heading.setFont(new Font("Serif", Font.BOLD, 24));
        add(heading);

        // Book Name
        lblBook = new JLabel("Book Name:");
        lblBook.setBounds(50, 80, 150, 25);
        add(lblBook);

        tfBookName = new JTextField();
        tfBookName.setBounds(200, 80, 400, 25);
        add(tfBookName);

        // Roll Number
        lblRoll = new JLabel("Roll Number:");
        lblRoll.setBounds(50, 130, 150, 25);
        add(lblRoll);

        tfRoll = new JTextField();
        tfRoll.setBounds(200, 130, 200, 25);
        add(tfRoll);

        // Student Name
        lblStudentName = new JLabel("Student Name:");
        lblStudentName.setBounds(50, 180, 150, 25);
        add(lblStudentName);

        tfStudentName = new JTextField();
        tfStudentName.setBounds(200, 180, 400, 25);
        add(tfStudentName);

        // Issue Date
        lblIssueDate = new JLabel("Issue Date:");
        lblIssueDate.setBounds(50, 230, 150, 25);
        add(lblIssueDate);

        issueDateChooser = new JDateChooser();
        issueDateChooser.setBounds(200, 230, 200, 25);
        add(issueDateChooser);

        // Return Date
        lblReturnDate = new JLabel("Return Date:");
        lblReturnDate.setBounds(50, 280, 150, 25);
        add(lblReturnDate);

        returnDateChooser = new JDateChooser();
        returnDateChooser.setBounds(200, 280, 200, 25);
        add(returnDateChooser);

        // Issue button
        issueBtn = new JButton("Issue");
        issueBtn.setBounds(200, 350, 100, 30);
        issueBtn.setBackground(Color.BLACK);
        issueBtn.setForeground(Color.WHITE);
        issueBtn.addActionListener(this);
        add(issueBtn);

        // Back button
        backBtn = new JButton("Back");
        backBtn.setBounds(350, 350, 100, 30);
        backBtn.setBackground(Color.BLACK);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == issueBtn) {
            String bookName = tfBookName.getText().trim();
            String roll = tfRoll.getText().trim();
            String studentName = tfStudentName.getText().trim();
            java.util.Date issueDate = issueDateChooser.getDate();
            java.util.Date returnDate = returnDateChooser.getDate();

            if (bookName.isEmpty() || roll.isEmpty() || studentName.isEmpty() || issueDate == null) {
                JOptionPane.showMessageDialog(this, "Please fill in all required fields (book, roll, name, issue date).");
                return;
            }

            java.sql.Date sqlIssueDate = new java.sql.Date(issueDate.getTime());
            java.sql.Date sqlReturnDate = returnDate != null ? new java.sql.Date(returnDate.getTime()) : null;

            try {
                Conn con = new Conn();
                String insertSQL = 
                  "INSERT INTO issued_books (book_name, roll_number, student_name, issue_date, return_date) " +
                  "VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = con.c.prepareStatement(insertSQL);
                pst.setString(1, bookName);
                pst.setString(2, roll);
                pst.setString(3, studentName);
                pst.setDate(4, sqlIssueDate);
                if (sqlReturnDate != null) pst.setDate(5, sqlReturnDate);
                else pst.setNull(5, Types.DATE);

                int affected = pst.executeUpdate();
                if (affected > 0) {
                    JOptionPane.showMessageDialog(this, "Book issued successfully!");
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to issue book.");
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            }

        } else if (ae.getSource() == backBtn) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new IssueBook();
    }
}
