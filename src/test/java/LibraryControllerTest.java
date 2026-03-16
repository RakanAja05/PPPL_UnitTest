import java.util.List;

import org.example.Book;
import org.example.LibraryController;
import org.example.LibraryModel;
import org.example.NotificationService;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class LibraryControllerTest {

    static {

        System.setProperty("net.bytebuddy.experimental", "true");
    }

    // MOCK: dependency dibuat oleh Mockito
    @Mock
    private LibraryModel model;

    // MOCK: dependency dibuat oleh Mockito
    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private LibraryController controller;

    @Test
    void checkBookAvailability_returnsTrue_whenModelSaysAvailable() {
        int bookId = 1;

        // STUB: mengatur return value dari mock
        when(model.isBookAvailable(bookId)).thenReturn(true);

        boolean result = controller.checkBookAvailability(bookId);

        assertTrue(result);
        verify(model).isBookAvailable(bookId);
    }

    @Test
    void checkBookAvailability_returnsFalse_whenModelSaysNotAvailable() {
        int bookId = 2;

        // STUB
        when(model.isBookAvailable(bookId)).thenReturn(false);

        boolean result = controller.checkBookAvailability(bookId);

        assertFalse(result);
        verify(model).isBookAvailable(bookId);
    }

    @Test
    void borrowBook_callsModelBorrowBook_whenBookAvailable() {
        int bookId = 10;
        String username = "alice";
        String title = "Clean Code";

        // STUB
        when(model.isBookAvailable(bookId)).thenReturn(true);
        // STUB
        when(model.getAllBooks()).thenReturn(List.of(new Book(bookId, title)));

        controller.borrowBook(bookId, username);

        verify(model).borrowBook(bookId, username);
        verify(notificationService).sendNotification(username, title);
    }

    @Test
    void borrowBook_doesNotCallModelBorrowBook_whenBookNotAvailable() {
        int bookId = 11;
        String username = "bob";

        // STUB
        when(model.isBookAvailable(bookId)).thenReturn(false);

        controller.borrowBook(bookId, username);

        verify(model, never()).borrowBook(bookId, username);
        verify(model, never()).getAllBooks();
        verify(notificationService, never()).sendNotification(org.mockito.Mockito.anyString(), org.mockito.Mockito.anyString());
    }

    @Test
    void borrowBook_callsDependencies_inCorrectOrder() {
        int bookId = 99;
        String username = "charlie";
        String title = "Refactoring";

        // STUB
        when(model.isBookAvailable(bookId)).thenReturn(true);
        when(model.getAllBooks()).thenReturn(List.of(new Book(bookId, title)));

        controller.borrowBook(bookId, username);

        InOrder inOrder = inOrder(model, notificationService);

        inOrder.verify(model).getAllBooks();
        inOrder.verify(model).borrowBook(bookId, username);
        inOrder.verify(notificationService).sendNotification(username, title);
    }
}
