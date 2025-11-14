package lms;

import java.awt.Color;
import java.awt.Image;
import java.sql.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener {

    JButton login, cancel;
    JTextField tfUserName, tfUserPassword;

    Login() {

        // For color change
        getContentPane().setBackground(Color.WHITE);

        // For layout change
        setLayout(null);

        JLabel userName = new JLabel("User Name : ");
        userName.setBounds(40, 20, 100, 20);
        add(userName);

        tfUserName = new JTextField();
        tfUserName.setBounds(140, 20, 150, 20);
        add(tfUserName);

        JLabel userPassword = new JLabel("Password : ");
        userPassword.setBounds(40, 70, 100, 20);
        add(userPassword);

        tfUserPassword = new JPasswordField();
        tfUserPassword.setBounds(140, 70, 150, 20);
        add(tfUserPassword);

        login = new JButton("Login");
        login.addActionListener(this);
        login.setBounds(40, 140, 100, 30);
        add(login);

        cancel = new JButton("Cancel");
        cancel.addActionListener(this);
        cancel.setBounds(180, 140, 100, 30);
        add(cancel);

//        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/clg_icon.jpeg"));
//        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
//        ImageIcon i3 = new ImageIcon(i2);
//        JLabel image = new JLabel(i3);
//        image.setBounds(350, 20, 200, 200);
//        add(image);

        setSize(600, 300);
        setLocation(500, 250);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == login) {
            String username = tfUserName.getText();
            String password = tfUserPassword.getText();

            // SQL query to check if the username and password match
            String query = "SELECT * FROM login WHERE username='" + username + "' AND password='" + password + "'";

            try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);  // Close login window

                    // If username is 'admin', redirect to Admin Dashboard
                    if (username.equals("admin")) {
                        new AdminDashboard();  // Create Admin Dashboard window
                    } else {
                        System.out.println("user login");
                        new UserDashboard();  // Create User Dashboard window
                    }

                } else {
                    JOptionPane.showMessageDialog(null, "You have entered wrong Username or Password");
                }
                c.s.close();  // Close connection

            } catch (Exception ae) {
                ae.printStackTrace();
            }

        } else if (e.getSource() == cancel) {
            setVisible(false);  // Close login window
        }
    }

    public static void main(String args[]) {
        new Login();
    }

}
