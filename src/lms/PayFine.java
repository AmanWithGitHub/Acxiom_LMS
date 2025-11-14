package lms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PayFine extends JFrame implements ActionListener {

    JTextField tfRoll;
    JLabel lblFine, lblName, lblBook;
    JButton checkBtn, payBtn;

    String rollNumber_global = "";

    PayFine() {
        setTitle("Pay Fine");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel heading = new JLabel("Pay Fine", JLabel.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setBounds(0, 10, 400, 40);
        add(heading);

        JLabel lbl1 = new JLabel("Enter Roll No:");
        lbl1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lbl1.setBounds(40, 70, 140, 30);
        add(lbl1);

        tfRoll = new JTextField();
        tfRoll.setBounds(180, 70, 150, 30);
        add(tfRoll);

        checkBtn = new JButton("Check Fine");
        checkBtn.setBounds(130, 120, 140, 35);
        checkBtn.addActionListener(this);
        add(checkBtn);

        lblName = new JLabel("");
        lblName.setBounds(40, 170, 300, 25);
        add(lblName);

        lblBook = new JLabel("");
        lblBook.setBounds(40, 200, 300, 25);
        add(lblBook);

        lblFine = new JLabel("");
        lblFine.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblFine.setBounds(40, 230, 300, 25);
        add(lblFine);

        payBtn = new JButton("Pay Now");
        payBtn.setBounds(130, 270, 140, 35);
        payBtn.addActionListener(this);
        payBtn.setEnabled(false);
        add(payBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        // -----------------------------------
        // CHECK FINE
        // -----------------------------------
        if (e.getSource() == checkBtn) {
            String roll = tfRoll.getText();
            rollNumber_global = roll;

            try {
                Conn c = new Conn();

                String q = "SELECT book_name, student_name, issue_date, return_date FROM issued_books WHERE roll_number = '" + roll + "' AND return_date IS NOT NULL";

                ResultSet rs = c.s.executeQuery(q);

                if (rs.next()) {

                    String book = rs.getString("book_name");
                    String student = rs.getString("student_name");
                    Date issue = rs.getDate("issue_date");
                    Date ret = rs.getDate("return_date");

                    long diff = ret.getTime() - issue.getTime();
                    long days = diff / (1000 * 60 * 60 * 24);

                    long fine = 0;
                    if (days > 14) {
                        fine = (days - 14) * 5;
                    }

                    lblName.setText("Student: " + student);
                    lblBook.setText("Book: " + book);
                    lblFine.setText("Fine Amount: ₹" + fine);

                    if (fine > 0) payBtn.setEnabled(true);
                    else payBtn.setEnabled(false);

                } else {
                    JOptionPane.showMessageDialog(null, "No returned book found for this roll no");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        // -----------------------------------
        // PAY FINE
        // -----------------------------------
        if (e.getSource() == payBtn) {
            try {
                Conn c = new Conn();

                String sql = "UPDATE issued_books SET fine_paid='yes' WHERE roll_number='" + rollNumber_global + "'";

                c.s.executeUpdate(sql);

                JOptionPane.showMessageDialog(null, "Fine Paid Successfully!");
                payBtn.setEnabled(false);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new PayFine();
    }
}
