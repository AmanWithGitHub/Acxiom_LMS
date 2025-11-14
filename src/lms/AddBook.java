package lms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddBook extends JFrame implements ActionListener {
    
    JTextField tftitle, tfauthor, tfisbn, tfpublisher;
    JButton submit, cancel;
    
    AddBook() {
        
        setSize(700, 450);
        setLocation(400, 150);
        setLayout(null);
        
        JLabel heading = new JLabel("Add New Book");
        heading.setBounds(250, 30, 500, 40);
        heading.setFont(new Font("serif", Font.BOLD, 28));
        add(heading);
        
        JLabel lbltitle = new JLabel("Title");
        lbltitle.setBounds(50, 100, 150, 30);
        lbltitle.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbltitle);
        
        tftitle = new JTextField();
        tftitle.setBounds(200, 100, 200, 30);
        add(tftitle);
        
        JLabel lblauthor = new JLabel("Author");
        lblauthor.setBounds(50, 150, 150, 30);
        lblauthor.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblauthor);
        
        tfauthor = new JTextField();
        tfauthor.setBounds(200, 150, 200, 30);
        add(tfauthor);
        
        JLabel lblisbn = new JLabel("ISBN");
        lblisbn.setBounds(50, 200, 150, 30);
        lblisbn.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblisbn);
        
        tfisbn = new JTextField();
        tfisbn.setBounds(200, 200, 200, 30);
        add(tfisbn);
        
        JLabel lblpublisher = new JLabel("Publisher");
        lblpublisher.setBounds(50, 250, 150, 30);
        lblpublisher.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblpublisher);
        
        tfpublisher = new JTextField();
        tfpublisher.setBounds(200, 250, 200, 30);
        add(tfpublisher);
        
        submit = new JButton("Submit");
        submit.setBounds(150, 330, 120, 30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        submit.addActionListener(this);
        add(submit);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(300, 330, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        cancel.addActionListener(this);
        add(cancel);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String title = tftitle.getText();
            String author = tfauthor.getText();
            String isbn = tfisbn.getText();
            String publisher = tfpublisher.getText();
            
            try {
                // No ID because it is AUTO_INCREMENT
                String query = "INSERT INTO books (title, author, isbn, publisher) VALUES ('" 
                                + title + "', '" + author + "', '" + isbn + "', '" + publisher + "')";
                
                Conn con = new Conn();
                con.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "Book Details Inserted Successfully");
                setVisible(false);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            
        } else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }
    
    public static void main(String[] args) {
        new AddBook();
    }
}
