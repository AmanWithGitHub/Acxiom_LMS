package lms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnBook extends JFrame implements ActionListener {

    JTextField booknameField, rollnumberField;
    JButton returnBtn, cancelBtn;

    public ReturnBook() {
        setSize(400, 300);
        setLocation(550, 250);
        setTitle("Return Book");
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Book Name:"));
        booknameField = new JTextField();
        add(booknameField);

        add(new JLabel("Roll Number:"));
        rollnumberField = new JTextField();
        add(rollnumberField);

        returnBtn = new JButton("Return Book");
        returnBtn.addActionListener(this);
        add(returnBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> setVisible(false));
        add(cancelBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String bookName = booknameField.getText();
        String rollNumber = rollnumberField.getText();

        try {
            Conn c = new Conn();

            // Fetch issue date
            String q = "SELECT issue_date FROM issued_books WHERE book_name='" + bookName +
                    "' AND roll_number='" + rollNumber + "' AND return_date IS NULL";

            ResultSet rs = c.s.executeQuery(q);

            if (rs.next()) {
                Date issue = rs.getDate("issue_date");

                LocalDate issueLocal = issue.toLocalDate();
                LocalDate today = LocalDate.now();

                long days = ChronoUnit.DAYS.between(issueLocal, today);
                long lateDays = days - 14;

                int fine = (lateDays > 0) ? (int) lateDays * 10 : 0;

                // Update return_date and fine
                String update = "UPDATE issued_books SET return_date='" + today + "', fine=" + fine +
                        " WHERE book_name='" + bookName + "' AND roll_number='" + rollNumber +
                        "' AND return_date IS NULL";

                c.s.executeUpdate(update);

                JOptionPane.showMessageDialog(null,
                        "Book Returned Successfully!\nFine: ₹" + fine);
            } else {
                JOptionPane.showMessageDialog(null, "Record Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ReturnBook();
    }
}
