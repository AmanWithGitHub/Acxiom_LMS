package lms;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewUsers extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewUsers() {
        setTitle("View Users");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Column Names
        String[] columns = {"ID", "Name", "Email", "Phone", "Course", "Branch"};

        // Table Model and JTable
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add User");
        addButton.addActionListener(e -> {
            setVisible(false);
            new AddUserForm(); // Open Add User Form
        });

        JButton removeButton = new JButton("Remove User");
        removeButton.addActionListener(e -> removeSelectedUser());

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            setVisible(false);
            new AdminDashboard(); // Open Admin Dashboard
        });

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        fetchUsers(); // Load Users from DB

        setVisible(true);
    }

    private void fetchUsers() {
        try {
            Conn con = new Conn();
            ResultSet rs = con.s.executeQuery("SELECT * FROM users");
            while (rs.next()) {
                String id = rs.getString("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                String course = rs.getString("course");
                String branch = rs.getString("branch");

                model.addRow(new Object[]{id, name, email, phone, course, branch});
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching users!");
        }
    }

    private void removeSelectedUser() {
        int row = table.getSelectedRow();
        if (row != -1) {
            String userId = table.getValueAt(row, 0).toString();
            try {
                Conn con = new Conn();
                con.s.executeUpdate("DELETE FROM users WHERE id = " + userId);
                model.removeRow(row);
                JOptionPane.showMessageDialog(this, "User deleted successfully!");
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error deleting user!");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a user to remove.");
        }
    }

    public static void main(String[] args) {
        new ViewUsers();
    }
}
