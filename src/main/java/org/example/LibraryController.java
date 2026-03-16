package org.example;

import java.util.List;

public class LibraryController {

    private final LibraryModel model;
    private final NotificationService notificationService;

    public LibraryController(LibraryModel model, NotificationService notificationService) {
        this.model = model;
        this.notificationService = notificationService;
    }

    public boolean checkBookAvailability(int bookId) {
        return model.isBookAvailable(bookId);
    }

    public void borrowBook(int bookId, String username) {
        boolean available = model.isBookAvailable(bookId);
        if (!available) {
            return;
        }

        List<Book> books = model.getAllBooks();
        String title = findTitle(books, bookId);

        model.borrowBook(bookId, username);
        notificationService.sendNotification(username, title);
    }

    private String findTitle(List<Book> books, int bookId) {
        if (books == null) {
            throw new IllegalArgumentException("books list is null");
        }
        for (Book book : books) {
            if (book.getId() == bookId) {
                return book.getTitle();
            }
        }
        throw new IllegalArgumentException("book not found: " + bookId);
    }
}
