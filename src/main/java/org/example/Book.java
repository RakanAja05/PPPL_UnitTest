package org.example;

public class Book {
    private final int id;
    private final String title;
    private boolean isBorrowed;

    public Book(int id, String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        this.id = id;
        this.title = title;
        this.isBorrowed = false;
    }

    public int getId() {return id;    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}
