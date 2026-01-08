package App;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class BookManager extends JFrame {
    private JTextField titleField, authorField, catField, searchField;
    private JTable bookTable;
    private DefaultTableModel model;

    public BookManager() {
        setTitle("Inventory Management - Add & Search");
        setSize(800, 600);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(236, 240, 241));

        // --- 1. TOP PANEL: ADD NEW BOOK ---
        JPanel addPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        addPanel.setBorder(BorderFactory.createTitledBorder("Add New Book Entry"));
        addPanel.setBackground(new Color(236, 240, 241));

        titleField = new JTextField();
        authorField = new JTextField();
        catField = new JTextField();
        JButton addBtn = new JButton("ADD BOOK");
        addBtn.setBackground(new Color(46, 204, 113)); // Green
        addBtn.setForeground(Color.WHITE);

        addPanel.add(new JLabel("Title:"));
        addPanel.add(titleField);
        addPanel.add(new JLabel("Author:"));
        addPanel.add(authorField);
        addPanel.add(new JLabel("Category:"));
        addPanel.add(catField);
        addPanel.add(new JLabel("")); // Empty space
        addPanel.add(addBtn);

        // --- 2. MIDDLE PANEL: SEARCH BAR ---
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(new Color(44, 62, 80)); // Dark Blue
        
        JLabel searchLbl = new JLabel("Search by Title: ");
        searchLbl.setForeground(Color.WHITE);
        searchField = new JTextField(25);
        searchPanel.add(searchLbl);
        searchPanel.add(searchField);

        // Combining Add and Search into a North Container
        JPanel northContainer = new JPanel(new BorderLayout());
        northContainer.add(addPanel, BorderLayout.NORTH);
        northContainer.add(searchPanel, BorderLayout.SOUTH);
        add(northContainer, BorderLayout.NORTH);

        // --- 3. CENTER PANEL: TABLE ---
        String[] columns = {"ID", "Title", "Author", "Category"};
        model = new DefaultTableModel(columns, 0);
        bookTable = new JTable(model);
        bookTable.setRowHeight(25);
        add(new JScrollPane(bookTable), BorderLayout.CENTER);

        // --- BUTTON ACTIONS ---

        // ADD LOGIC
        addBtn.addActionListener(e -> addBook());

        // SEARCH LOGIC (As you type)
        searchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                loadBooks(searchField.getText());
            }
        });

        loadBooks(""); // Initial load to show all books
    }

    private void addBook() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String cat = catField.getText().trim();

        if (title.isEmpty() || author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!");
            return;
        }

        try (Connection conn = DBConnection.connect()) {
            String sql = "INSERT INTO books (title, author, category) VALUES (?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, title);
            pst.setString(2, author);
            pst.setString(3, cat);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Added Successfully!");
            titleField.setText(""); authorField.setText(""); catField.setText("");
            loadBooks(""); // Refresh table
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void loadBooks(String filter) {
        model.setRowCount(0);
        try (Connection conn = DBConnection.connect()) {
            String sql = "SELECT * FROM books WHERE title LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + filter + "%");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category")
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
