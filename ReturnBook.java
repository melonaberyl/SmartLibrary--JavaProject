package App;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ReturnBook extends JFrame {
    JTextField issueIdField;

    public ReturnBook() {
        setTitle("Return Book System");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(44, 62, 80));

        JLabel title = new JLabel("RETURN PROCESSING");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(231, 76, 60));
        title.setBounds(100, 20, 250, 30);
        add(title);

        JLabel lbl = new JLabel("Enter Issue ID:");
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(50, 80, 100, 30);
        add(lbl);

        issueIdField = new JTextField();
        issueIdField.setBounds(160, 80, 150, 30);
        add(issueIdField);

        JButton btnReturn = new JButton("CONFIRM RETURN");
        btnReturn.setBounds(100, 150, 200, 40);
        btnReturn.setBackground(new Color(231, 76, 60));
        btnReturn.setForeground(Color.WHITE);
        btnReturn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(btnReturn);

        btnReturn.addActionListener(e -> {
            String id = issueIdField.getText();
            if(id.isEmpty()) return;

            try (Connection conn = DBConnection.connect()) {
                // Delete the record from issued_books
                String sql = "DELETE FROM issued_books WHERE issue_id = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(id));
                
                int deleted = pst.executeUpdate();
                if(deleted > 0) {
                    JOptionPane.showMessageDialog(this, "Book Returned Successfully!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Error: Issue ID not found!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID Format");
            }
        });
    }
}