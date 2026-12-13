package com.library.ui;

import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.service.Library;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private Library library = new Library();
    private ItemFormPanel formPanel = new ItemFormPanel();

    private String[] columns = {"ID", "Title", "Author", "Year", "Genre", "Status"};
    private DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private JTable table = new JTable(model);

    private JTextField searchField = new JTextField(15);

    public MainFrame() {
        setTitle("Library Management System");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel topPanel = new JPanel(new BorderLayout(20, 0));
        topPanel.add(formPanel, BorderLayout.WEST);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton searchBtn = new JButton("Search");
        JButton resetBtn = new JButton("Show All");
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(resetBtn);
        topPanel.add(searchPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel sideButtons = new JPanel(new GridLayout(3, 1, 5, 5));
        JButton borrowBtn = new JButton("Borrow / Return");
        JButton deleteBtn = new JButton("Delete");
        JButton detailsBtn = new JButton("Details");
        sideButtons.add(borrowBtn);
        sideButtons.add(deleteBtn);
        sideButtons.add(detailsBtn);
        add(sideButtons, BorderLayout.EAST);

        formPanel.onAdd(e -> {
            try {
                String title = formPanel.getTitleInput();
                String author = formPanel.getAuthorInput();
                int year = Integer.parseInt(formPanel.getYearInput().trim());
                String genre = formPanel.getGenreInput();

                library.addBook(title, year, author, genre);
                formPanel.clearInputs();
                refresh(library.getAll());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Year must be a valid number.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        formPanel.onEdit(e -> {
            int id = selectedId();
            if (id == -1) {
                JOptionPane.showMessageDialog(this, "Select a book row first.");
                return;
            }
            try {
                String title = formPanel.getTitleInput();
                String author = formPanel.getAuthorInput();
                int year = Integer.parseInt(formPanel.getYearInput().trim());
                String genre = formPanel.getGenreInput();

                library.updateBook(id, title, year, author, genre);
                formPanel.clearInputs();
                refresh(library.getAll());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Year must be a valid number.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        deleteBtn.addActionListener(e -> {
            int id = selectedId();
            if (id == -1) {
                JOptionPane.showMessageDialog(this, "Select a row to delete.");
                return;
            }
            library.remove(id);
            formPanel.clearInputs();
            refresh(library.getAll());
        });

        borrowBtn.addActionListener(e -> {
            int id = selectedId();
            if (id == -1) {
                JOptionPane.showMessageDialog(this, "Select a book row first.");
                return;
            }
            LibraryItem item = library.getById(id);
            if (item instanceof Borrowable) {
                Borrowable b = (Borrowable) item;
                if (b.isBorrowed()) {
                    b.returnItem();
                } else {
                    String name = JOptionPane.showInputDialog(this, "Enter borrower name:");
                    if (name == null) return;
                    try {
                        b.borrow(name);
                    } catch (IllegalArgumentException ex) {
                        JOptionPane.showMessageDialog(this, ex.getMessage());
                    }
                }
                refresh(library.getAll());
            }
        });

        searchBtn.addActionListener(e -> refresh(library.search(searchField.getText())));
        resetBtn.addActionListener(e -> {
            searchField.setText("");
            refresh(library.getAll());
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int id = selectedId();
            if (id == -1) return;
            LibraryItem item = library.getById(id);
            if (item instanceof Book) {
                formPanel.setBookData((Book) item);
            }
        });

        detailsBtn.addActionListener(e -> {
            int id = selectedId();
            if (id == -1) {
                JOptionPane.showMessageDialog(this, "Select a book row first.");
                return;
            }
            JOptionPane.showMessageDialog(this, library.getById(id).getDetails());
        });
    }

    private int selectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return (int) model.getValueAt(row, 0);
    }

    private void refresh(LibraryItem[] items) {
        model.setRowCount(0);
        for (LibraryItem item : items) {
            if (item instanceof Book) {
                Book b = (Book) item;
                String status = b.isBorrowed() ? "Borrowed (" + b.getBorrower() + ")" : "Available";
                model.addRow(new Object[]{
                        b.getId(), b.getTitle(), b.getAuthor(), b.getYear(), b.getGenre(), status
                });
            }
        }
    }

    public static void main(String[] args) {
        MainFrame frame = new MainFrame();
        frame.setVisible(true);
    }
}