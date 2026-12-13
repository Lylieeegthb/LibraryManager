package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;
import java.util.Arrays;

public class Library {
    private LibraryItem[] items = new LibraryItem[100];
    private int count = 0;
    private int nextId = 1;

    public void addBook(String title, int year, String author, String genre) {
        if (count >= items.length) {
            return;
        }
        Book book = new Book(nextId, title, year, author, genre);
        items[count] = book;
        count++;
        nextId++;
    }
    public LibraryItem[] getAll() {
        LibraryItem[] active = new LibraryItem[count];
        for (int i = 0; i < count; i++) {
            active[i] = items[i];
        }
        return active;
    }
    public LibraryItem getById(int id) {
        for (int i = 0; i < count; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }
    public void updateBook(int id, String title, int year, String author, String genre) {
        for (int i = 0; i < count; i++) {
            if (items[i].getId() == id && items[i] instanceof Book) {
                Book book = (Book) items[i];
                book.setTitle(title);
                book.setYear(year);
                book.setAuthor(author);
                book.setGenre(genre);
                break;
            }
        }
    }
    public void remove(int id) {
        for (int i = 0; i < count; i++) {
            if (items[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    items[j] = items[j + 1];
                }
                items[count - 1] = null;
                count--;
                break;
            }
        }
    }
    public LibraryItem[] search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAll();
        }
        String q = keyword.trim().toLowerCase();
        LibraryItem[] results = new LibraryItem[count];
        int found = 0;

        for (int i = 0; i < count; i++) {
            LibraryItem item = items[i];
            boolean hit = item.getTitle().toLowerCase().contains(q);
            if (!hit && item instanceof Book) {
                hit = ((Book) item).getAuthor().toLowerCase().contains(q);
            }
            if (hit) {
                results[found] = item;
                found++;
            }
        }
        return Arrays.copyOf(results, found);
    }
}