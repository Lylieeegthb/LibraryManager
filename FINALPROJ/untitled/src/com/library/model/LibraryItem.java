package com.library.model;

    import java.time.Year;

    public abstract class LibraryItem{
        private int id;
        private int year;
        private String title;

        public LibraryItem(int id, String title, int year){
            int max = Year.now().getValue();
            if(title == null || title.trim(). isEmpty()){
                throw new IllegalArgumentException("Title cannot be empty.");
            }
            if(year < 1450 || year > max){
                throw new IllegalArgumentException("Year must be 1450 to" + max + ".");
            }
            this.id = id;
            this.title = title.trim();
            this.year = year;
        }
        public int getId(){
            return id;
        }
        public String getTitle(){
            return title;
        }
        public int getYear(){
            return year;
        }
        public void setTitle(String title){
            if(title == null || title.trim(). isEmpty()){
                throw new IllegalArgumentException("Title cannot be empty.");
            }
            this.title = title.trim();
        }
        public void setYear(int year){
            int max = Year.now().getValue();
            if(year < 1450 || year > max){
                throw new IllegalArgumentException("Year must be 1450 to " + max + ".");
            }
            this.year = year;
        }
        public abstract String getDetails();

        public String toString(){
            return id + " - " + title + " ("+ year + ")";
        }
    }
