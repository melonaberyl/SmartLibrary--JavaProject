package App;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RegisterPage extends JFrame {
    JTextField userField, emailField;
    JPasswordField passField;

    public RegisterPage() {
        setTitle("Library System - Create Account");
        setSize(450, 500); // Taller to fit more fields
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main Background Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(44, 62, 80)); // Matching Navy Blue
        add(panel);

        // Header Title
        JLabel title = new JLabel("JOIN US");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(46, 204, 113)); // Fresh Green
        title.setBounds(165, 30, 150, 40);
        panel.add(title);

        // Username Label & Field
        JLabel lblUser = new JLabel("Username");
        lblUser.setForeground(Color.LIGHT_GRAY);
        lblUser.setBounds(75, 90, 100, 20);
        panel.add(lblUser);

        userField = new JTextField();
        userField.setBounds(75, 115, 300, 35);
        userField.setBackground(new Color(52, 73, 94));
        userField.setForeground(Color.WHITE);
        userField.setCaretColor(Color.WHITE);
        userField.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219)));
        panel.add(userField);

        // Email Label & Field
        JLabel lblEmail = new JLabel("Email Address");
        lblEmail.setForeground(Color.LIGHT_GRAY);
        lblEmail.setBounds(75, 165, 100, 20);
        panel.add(lblEmail);

        emailField = new JTextField();
        emailField.setBounds(75, 190, 300, 35);
        emailField.setBackground(new Color(52, 73, 94));
        emailField.setForeground(Color.WHITE);
        emailField.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219)));
        panel.add(emailField);

        // Password Label & Field
        JLabel lblPass = new JLabel("Password");
        lblPass.setForeground(Color.LIGHT_GRAY);
        lblPass.setBounds(75, 240, 100, 20);
        panel.add(lblPass);

        passField = new JPasswordField();
        passField.setBounds(75, 265, 300, 35);
        passField.setBackground(new Color(52, 73, 94));
        passField.setForeground(Color.WHITE);
        passField.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219)));
        panel.add(passField);

        // Register Button
        JButton regBtn = new JButton("CREATE ACCOUNT");
        regBtn.setBounds(75, 330, 300, 45);
        regBtn.setBackground(new Color(46, 204, 113)); // Green
        regBtn.setForeground(Color.WHITE);
        regBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        regBtn.setFocusPainted(false);
        regBtn.setBorder(null);
        regBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(regBtn);

        // Back to Login Link
        JButton loginLink = new JButton("Already have an account? Log In");
        loginLink.setBounds(100, 390, 250, 30);
        loginLink.setForeground(new Color(52, 152, 219)); // Blue
        loginLink.setContentAreaFilled(false);
        loginLink.setBorderPainted(false);
        panel.add(loginLink);

        // Actions
        regBtn.addActionListener(e -> registerAction());
        loginLink.addActionListener(e -> { new LoginPage().setVisible(true); dispose(); });
    }

    private void registerAction() {
        String user = userField.getText();
        String email = emailField.getText();
        String pass = new String(passField.getPassword());

        if(user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fields cannot be empty!");
            return;
        }

        try (Connection conn = DBConnection.connect()) {
            String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, user);
            pst.setString(2, pass);
            pst.setString(3, email);
            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(this, "Success! Please log in.");
            new LoginPage().setVisible(true);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Registration Failed: " + ex.getMessage());
        }
    }
}
