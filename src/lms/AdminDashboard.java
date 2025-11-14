package lms;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AdminDashboard extends JFrame implements ActionListener {

    JButton bookManageBtn, utilityBtn, userManageBtn;

    AdminDashboard() {
        setTitle("Library Management System - Admin Dashboard");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        // Header
        JLabel heading = new JLabel("Admin Dashboard", JLabel.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(new Color(33, 150, 243));
        heading.setBorder(BorderFactory.createEmptyBorder(30, 10, 20, 10));
        add(heading, BorderLayout.NORTH);

        // Center Panel
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 30, 30));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        centerPanel.setBackground(new Color(245, 245, 245));
        add(centerPanel, BorderLayout.CENTER);

        // Buttons
        bookManageBtn = createButton("📚 Manage Books");
        utilityBtn = createButton("🛠️ Utilities");
        userManageBtn = createButton("👥 User Management");

        centerPanel.add(bookManageBtn);
        centerPanel.add(utilityBtn);
        centerPanel.add(userManageBtn);

        bookManageBtn.addActionListener(this);
        utilityBtn.addActionListener(this);
        userManageBtn.addActionListener(this);

        // Bottom Exit
        JButton logoutBtn = new JButton("🚪 Logout");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);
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

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 20));
        button.setFocusPainted(false);
        button.setBackground(new Color(33, 150, 243));
        button.setForeground(Color.WHITE);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    public void actionPerformed(ActionEvent ae) {
        Object src = ae.getSource();
        
        if (src == bookManageBtn) {
            showBookManagementOptions();
        } else if (src == utilityBtn) {
            showUtilityOptions();
        } else if (src == userManageBtn) {
            new ViewUsers();
        }
    }

    private void showBookManagementOptions() {
        String[] options = { "Add Book", "View Books", "Issue Book", "Return Book" };
        String choice = (String) JOptionPane.showInputDialog(this, "Select an action:", "Manage Books", 
                         JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice != null) {
            switch (choice) {
                case "Add Book":
                    new AddBook();
                    break;
                case "View Books":
                    new ViewBooks();
                    break;
                case "Issue Book":
                    new IssueBook();
                    break;
                case "Return Book":
                    new ReturnBook();
                    break;
            }
        }
    }

    private void showUtilityOptions() {
        String[] options = { "Notepad", "Calculator" };
        String choice = (String) JOptionPane.showInputDialog(this, "Select a utility:", "Utilities", 
                         JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice != null) {
            switch (choice) {
                case "Notepad":
                    try {
                        Runtime.getRuntime().exec("notepad.exe");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                case "Calculator":
                    try {
                        Runtime.getRuntime().exec("calc.exe");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
            }
        }
    }

    public static void main(String[] args) {
        new AdminDashboard();
    }
}
