package lms;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class ViewBooks extends JFrame implements ActionListener {
    
    JTable table;
    JButton back, delete;
    
    ViewBooks() {
        
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(new Color(240, 248, 255));
        setLayout(null);
        
        JLabel heading = new JLabel("View Books");
        heading.setBounds(550, 30, 500, 50);
        heading.setFont(new Font("Times New Roman", Font.BOLD, 40));
        heading.setForeground(new Color(0, 51, 102));
        add(heading);
        
        table = new JTable();
        table.setFont(new Font("Tahoma", Font.PLAIN, 16));
        table.setRowHeight(25);
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(100, 120, 1200, 500);
        add(jsp);
        
        back = new JButton("Back to Dashboard");
        back.setBounds(450, 650, 180, 40);
        back.setBackground(new Color(0, 102, 204));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD, 18));
        back.addActionListener(this);
        add(back);
        
        delete = new JButton("Delete Selected Book");
        delete.setBounds(750, 650, 220, 40);
        delete.setBackground(new Color(204, 0, 0));
        delete.setForeground(Color.WHITE);
        delete.setFont(new Font("Tahoma", Font.BOLD, 18));
        delete.addActionListener(this);
        add(delete);
        
        showBooks();
        
        setVisible(true);
    }
    
    public void showBooks() {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT id, title, author, isbn, publisher FROM books");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
//            new AdminDashboard(); // Open Dashboard
        } else if (ae.getSource() == delete) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this book?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = (int) table.getValueAt(selectedRow, 0); // id is at column 0
                    try {
                        Conn c = new Conn();
                        String query = "DELETE FROM books WHERE id = " + id;
                        c.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null, "Book Deleted Successfully!");
                        showBooks(); // Refresh table
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Please select a book to delete!");
            }
        }
    }
    
    public static void main(String[] args) {
        new ViewBooks();
    }
}
