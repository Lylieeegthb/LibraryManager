package com.library.model;

    public class Book extends LibraryItem implements Borrowable{
        private String author;
        private String genre;
        private boolean borrowed;
        private String borrower="";

        public Book(int id, String title, int year, String author, String genre) {
            super(id, title, year);
            if (author == null || author.trim().isEmpty()) {
                throw new IllegalArgumentException("Author cannot be empty.");
            }
            if (genre == null || genre.trim().isEmpty()) {
                throw new IllegalArgumentException("Genre cannot be empty.");
            }
            this.author = author.trim();
            this.genre = genre.trim();
        }
        public String getAuthor(){
            return author;
        }
        public String getGenre(){
            return genre;
        }
        public String getBorrower(){
            return borrower;
        }
        public void setAuthor(String author) {
            if (author == null || author.trim().isEmpty()) {
                throw new IllegalArgumentException("Author cannot be empty.");
            }
            this.author = author.trim();
        }
        public void setGenre(String genre) {
            if (genre == null || genre.trim().isEmpty()) {
                throw new IllegalArgumentException("Genre cannot be empty.");
            }
            this.genre = genre.trim();
        }
        public void borrow(String name) {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Borrower name cannot be empty.");
            }
            this.borrowed = true;
            this.borrower = name.trim();
        }
        public void returnItem(){
            borrowed = false;
            borrower = "";
        }
        public boolean isBorrowed(){
            return borrowed;
        }
        public String getDetails(){
            return getTitle() + " - " + author + " (" + getYear() + ") | " + genre + " | " + (borrowed ? "Borrowed by " + borrower : "Available");
        }
        public String toString(){
            return getDetails();
        }
    }