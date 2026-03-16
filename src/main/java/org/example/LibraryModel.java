package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryModel {
    private final List<Book> books;

    public LibraryModel() {
        this.books = new ArrayList<>();
    }

    public LibraryModel(List<Book> books) {
        this.books = new ArrayList<>(books == null ? List.of() : books);
    }

    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(books);
    }

    public boolean isBookAvailable(int bookId) {
        Book book = findById(bookId);
        return book != null && !book.isBorrowed();
    }

    public void borrowBook(int bookId, String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username must not be blank");
        }

        Book book = findById(bookId);
        if (book == null) {
            throw new IllegalArgumentException("book not found: " + bookId);
        }
        if (book.isBorrowed()) {
            throw new IllegalStateException("book already borrowed: " + bookId);
        }

        book.setBorrowed(true);
    }

    private Book findById(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                return book;
            }
        }
        return null;
    }
}
