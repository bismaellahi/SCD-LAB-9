import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class LibraryServiceTest {
    @Test
    void addBookIncreasesCopies() {
        LibraryService service = new LibraryService();
        assertEquals(3, service.addBook("Clean Code", 3));
    }
    @Test
    void issueBookDecreasesCopies() throws BookUnavailableException {
        LibraryService service = new LibraryService();
        service.addBook("Clean Code", 2);
        assertEquals(1, service.issueBook("Clean Code"));
    }
    @Test
    void returnBookIncreasesCopies() throws BookUnavailableException {
        LibraryService service = new LibraryService();
        service.addBook("Clean Code", 1);
        service.issueBook("Clean Code");
        assertEquals(1, service.returnBook("Clean Code"));
    }
    // Edge case: book exists but has zero copies
    @Test
    void issueBookThrowsWhenUnavailable() {
        LibraryService service = new LibraryService();
        service.addBook("Clean Code", 0);
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Clean Code"));
    }
    // Edge case: book was never added
    @Test
    void issueUnknownBookThrows() {
        LibraryService service = new LibraryService();
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Never Added"));
    }
    // Edge case: negative number of copies
    @Test
    void addNegativeCopiesThrows() {
        LibraryService service = new LibraryService();
        assertThrows(IllegalArgumentException.class, () -> service.addBook("Clean Code", -2));
    }
    // Edge case: returning a book the library never had
    @Test
    void returnUnknownBookThrows() {
        LibraryService service = new LibraryService();
        assertThrows(IllegalArgumentException.class, () -> service.returnBook("Never Added"));
    }
}
