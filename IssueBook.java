package App;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class IssueBook extends JFrame {
    // Component declarations
    private JTextField bookIdField, studentField;
    private JButton issueBtn, backBtn;

    public IssueBook() {
        // Window Settings
        setTitle("Library System - Issue Book");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null); // Centers window on screen
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // UI Labels and Fields
        JLabel lblBookId = new JLabel("Enter Book ID:");
        lblBookId.setBounds(50, 40, 120, 30);
        add(lblBookId);

        bookIdField = new JTextField();
        bookIdField.setBounds(180, 40, 150, 30);
        add(bookIdField);

        JLabel lblStudent = new JLabel("Student Name:");
        lblStudent.setBounds(50, 90, 120, 30);
        add(lblStudent);

        studentField = new JTextField();
        studentField.setBounds(180, 90, 150, 30);
        add(studentField);

        // Buttons
        issueBtn = new JButton("Issue Book");
        issueBtn.setBounds(50, 160, 130, 40);
        issueBtn.setBackground(new Color(46, 204, 113)); // Green color
        issueBtn.setForeground(Color.WHITE);
        add(issueBtn);

        backBtn = new JButton("Cancel");
        backBtn.setBounds(200, 160, 130, 40);
        add(backBtn);

        // --- BUTTON ACTIONS ---

        issueBtn.addActionListener(e -> processIssue());

        backBtn.addActionListener(e -> dispose());
    }

    private void processIssue() {
        String bIdStr = bookIdField.getText().trim();
        String studentName = studentField.getText().trim();

        // 1. Validation: Check if fields are empty
        if (bIdStr.isEmpty() || studentName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        try (Connection conn = DBConnection.connect()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "Database connection failed!");
                return;
            }

            // 2. CHECK: Does the book exist in the 'books' table?
            String checkSql = "SELECT title FROM books WHERE book_id = ?";
            PreparedStatement checkPst = conn.prepareStatement(checkSql);
            checkPst.setInt(1, Integer.parseInt(bIdStr));
            ResultSet rs = checkPst.executeQuery();

            if (rs.next()) {
                // Book found!
                String bookTitle = rs.getString("title");

                // 3. INSERT: Record the transaction
                String issueSql = "INSERT INTO issued_books (book_id, student_name) VALUES (?, ?)";
                PreparedStatement issuePst = conn.prepareStatement(issueSql);
                issuePst.setInt(1, Integer.parseInt(bIdStr));
                issuePst.setString(2, studentName);
                issuePst.executeUpdate();

                JOptionPane.showMessageDialog(this, "SUCCESS!\nBook: " + bookTitle + "\nIssued to: " + studentName);
                dispose(); // Close window
            } else {
                // Book not found
                JOptionPane.showMessageDialog(this, "ERROR: Book ID " + bIdStr + " does not exist in our records.");
            }

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Please enter a numeric value for Book ID.");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }
}