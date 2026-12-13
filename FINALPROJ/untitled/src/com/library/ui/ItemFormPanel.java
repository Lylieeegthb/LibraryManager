package com.library.ui;

import com.library.model.Book;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ItemFormPanel extends JPanel {
    private final JTextField titleField = new JTextField(12);
    private final JTextField authorField = new JTextField(12);
    private final JTextField yearField = new JTextField(6);
    private final JComboBox<String> genreBox = new JComboBox<>(
            new String[]{"Fiction", "Non-Fiction", "Science", "History", "Programming", "Other"});

    private final JButton addButton = new JButton("Add");
    private final JButton editButton = new JButton("Edit");

    public ItemFormPanel() {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));

        JPanel fields = new JPanel(new GridLayout(4, 2, 8, 5));
        fields.add(new JLabel("Title:"));
        fields.add(titleField);
        fields.add(new JLabel("Author:"));
        fields.add(authorField);
        fields.add(new JLabel("Year:"));
        fields.add(yearField);
        fields.add(new JLabel("Genre:"));
        fields.add(genreBox);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.add(addButton);
        actions.add(editButton);

        add(fields, BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);
    }

    public String getTitleInput() {
        return titleField.getText();
    }

    public String getAuthorInput() {
        return authorField.getText();
    }

    public String getYearInput() {
        return yearField.getText();
    }

    public String getGenreInput() {
        return (String) genreBox.getSelectedItem();
    }

    public void setBookData(Book b) {
        titleField.setText(b.getTitle());
        authorField.setText(b.getAuthor());
        yearField.setText(String.valueOf(b.getYear()));
        genreBox.setSelectedItem(b.getGenre());
    }

    public void clearInputs() {
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
    }

    public void onAdd(ActionListener l) {
        addButton.addActionListener(l);
    }

    public void onEdit(ActionListener l) {
        editButton.addActionListener(l);
    }
}