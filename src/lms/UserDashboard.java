package lms;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class UserDashboard extends JFrame implements ActionListener {

    JButton viewBooksBtn, payFineBtn;

    UserDashboard() {
        setTitle("Library Management System - User Dashboard");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        // Heading
        JLabel heading = new JLabel("User Dashboard", JLabel.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(new Color(33, 150, 243));
        heading.setBorder(BorderFactory.createEmptyBorder(30, 10, 20, 10));
        add(heading, BorderLayout.NORTH);

        // Button panel
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));

        viewBooksBtn = new JButton("📚 View Available Books");
        viewBooksBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        viewBooksBtn.setBackground(new Color(76, 175, 80));
        viewBooksBtn.setForeground(Color.WHITE);
        viewBooksBtn.setFocusPainted(false);
        viewBooksBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        viewBooksBtn.setPreferredSize(new Dimension(250, 50));
        viewBooksBtn.addActionListener(this);

        // ⭐ NEW BUTTON → Pay Fine
        payFineBtn = new JButton("💰 Pay Fine");
        payFineBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        payFineBtn.setBackground(new Color(255, 152, 0));
        payFineBtn.setForeground(Color.WHITE);
        payFineBtn.setFocusPainted(false);
        payFineBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        payFineBtn.setPreferredSize(new Dimension(250, 50));
        payFineBtn.addActionListener(this);

        centerPanel.add(viewBooksBtn);
        centerPanel.add(payFineBtn); // ⭐ add here
        add(centerPanel, BorderLayout.CENTER);

        // Logout
        JButton logoutBtn = new JButton("🚪 Logout");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> {
            setVisible(false);
            new Login();
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(245, 245, 245));
        bottomPanel.add(logoutBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == viewBooksBtn) {
            new ViewBooks();
        }
        if (e.getSource() == payFineBtn) {
            new PayFine();   // ⭐ OPEN NEW FINE PAGE
        }
    }

    public static void main(String[] args) {
        new UserDashboard();
    }
}
