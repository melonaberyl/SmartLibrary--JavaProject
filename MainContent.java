package App;

import javax.swing.*;
import java.awt.*;

public class MainContent extends JFrame {

    public MainContent() {
        setTitle("Library Management System - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // 1. TOP HEADER PANEL
        JPanel header = new JPanel();
        header.setPreferredSize(new Dimension(900, 80));
        header.setBackground(new Color(44, 62, 80));
        JLabel title = new JLabel("LIBRARY MANAGEMENT DASHBOARD");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title);

        // 2. CENTER MENU PANEL (Using GridBagLayout for perfect centering)
        JPanel menuPanel = new JPanel(new GridBagLayout());
        menuPanel.setBackground(new Color(236, 240, 241));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // Padding between buttons

        // Define Buttons
        JButton btnView = createMenuButton("Manage Books", new Color(52, 152, 219));
        JButton btnIssue = createMenuButton("Issue Book", new Color(46, 204, 113));
        JButton btnLogout = createMenuButton("Logout", new Color(231, 76, 60));
        JButton btnReturn = createMenuButton("Return Book", new Color(230, 126, 34));
        // Add buttons to grid
        gbc.gridx = 0; gbc.gridy = 0;
        menuPanel.add(btnView, gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        menuPanel.add(btnIssue, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2; // Span across two columns
        menuPanel.add(btnLogout, gbc);
        
        gbc.gridx = 2; gbc.gridy = 0;
        menuPanel.add(btnReturn, gbc);

        // 3. ADD PANELS TO FRAME
        add(header, BorderLayout.NORTH);
        add(menuPanel, BorderLayout.CENTER);

        // --- BUTTON ACTIONS (Rectified) ---

        btnView.addActionListener(e -> {
            // This opens your BookManager.java file
            new BookManager().setVisible(true);
        });

        btnIssue.addActionListener(e -> {
            // This opens your IssueBook.java file
            new IssueBook().setVisible(true);
        });
        btnReturn.addActionListener(e -> {
            new ReturnBook().setVisible(true);
        });

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new LoginPage().setVisible(true);
                dispose();
            }
        });
    }

    // Helper method to create large, styled "Card" buttons
    private JButton createMenuButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(220, 100)); // Large card size
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createRaisedBevelBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}