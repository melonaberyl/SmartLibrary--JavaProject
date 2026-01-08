package App;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JFrame {
    JTextField userField;
    JPasswordField passField;

    public LoginPage() {
        setTitle("Library System - Login");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main Panel with Background Color
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(44, 62, 80)); // Dark Navy Blue
        add(panel);

        // Title
        JLabel title = new JLabel("WELCOME BACK");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setBounds(110, 30, 250, 40);
        panel.add(title);

        // Inputs
        JLabel lblUser = new JLabel("Username");
        lblUser.setForeground(new Color(189, 195, 199));
        lblUser.setBounds(75, 100, 100, 20);
        panel.add(lblUser);

        userField = new JTextField();
        userField.setBounds(75, 120, 300, 35);
        userField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        userField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(userField);

        JLabel lblPass = new JLabel("Password");
        lblPass.setForeground(new Color(189, 195, 199));
        lblPass.setBounds(75, 170, 100, 20);
        panel.add(lblPass);

        passField = new JPasswordField();
        passField.setBounds(75, 190, 300, 35);
        panel.add(passField);

        // Login Button
        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(75, 250, 300, 40);
        loginBtn.setBackground(new Color(52, 152, 219)); // Bright Blue
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setFocusPainted(false);
        loginBtn.setBorder(null);
        panel.add(loginBtn);

        // Register Link
        JButton regBtn = new JButton("Create an account");
        regBtn.setBounds(140, 300, 180, 30);
        regBtn.setForeground(new Color(46, 204, 113)); // Green text
        regBtn.setContentAreaFilled(false);
        regBtn.setBorderPainted(false);
        panel.add(regBtn);

        loginBtn.addActionListener(e -> loginUser());
        regBtn.addActionListener(e -> { new RegisterPage().setVisible(true); dispose(); });
    }

    private void loginUser() {
        try (Connection conn = DBConnection.connect()) {
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, userField.getText());
            pst.setString(2, new String(passField.getPassword()));
            ResultSet rs = pst.executeQuery();
            if(rs.next()) { new MainContent().setVisible(true); dispose(); }
            else { JOptionPane.showMessageDialog(this, "Invalid Credentials"); }
        } catch (Exception ex) { ex.printStackTrace(); }
    }
}