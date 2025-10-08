package cda.library.model;

import java.time.LocalDate;
import java.sql.Date;


public class Book {
    private int id;
    private String title;
    private LocalDate release_date;
    private boolean isAvailable;
    private int author;
    private int editor;

    public Book() {
    }

    public Book(int id, String title, LocalDate release_date, boolean isAvailable, int author, int editor) {
        this.id = id;
        this.title = title;
        this.release_date = release_date;
        this.isAvailable = isAvailable;
        this.author = author;
        this.editor = editor;
    }
    
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getRelease_date() {
        return release_date;
    }

    public Date getRelease_date_date() {
        return Date.valueOf(release_date);
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public int getAuthor() {
        return author;
    }

    public int getEditor() {
        return editor;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setRelease_date(LocalDate release_date) {
        this.release_date = release_date;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public void setAuthor(int author) {
        this.author = author;
    }

    public void setEditor(int editor) {
        this.editor = editor;
    }


   
    
}

