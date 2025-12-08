package s1_t4_l1_ex1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LbraryManagerTest {

    private LibraryManager library;

    @BeforeEach
    @DisplayName("Creating a new fresh library after each test")
    void setUp() {
        library = new LibraryManager();
    }

    @DisplayName("Verify that the booksList is NOT empty after create and adding a book")
    @Test
    void testBooksListNoEmptyAfterBookCreation () {
        assertNotNull(library.getBooks(), "The list did NOT exist");
    }

    @DisplayName("Test size of books list after adding different books")
    @Test
    void testSizeBooksListAfterInsertions() {
        library.addBook(new Book("Siddhartha"));
        library.addBook(new Book("The Alchemist"));
        library.addBook(new Book("Brave new world"));

        assertEquals(3, library.getBooks().size(), "The list size should " +
                "be 3 after adding three unique books");
    }

    @DisplayName("Test that the list contains a specific book in its correct position")
    @Test
    void testABookInASpecificPosition() {
        library.addBook(new Book("The lord of the rings"));
        library.addBook(new Book("Dune"));

        assertEquals("Dune", library.getBooks().get(0).getTitle());
    }

    @DisplayName("Test that there are no duplicate book titles in the list")
    @Test
    void testBooksListNotHasDuplicatedTitles() {
        library.addBook(new Book("In cold blood"));
        library.addBook(new Book("In cold blood"));
        library.addBook(new Book("in cold blood"));
        library.addBook(new Book("IN COLD BLOOD"));

        assertEquals(1, library.getBooks().size());
    }

    @DisplayName("Test that a book title can be found by its specific position")
    @Test
    void testGetBookTitleFromPosition() {
        library.addBook(new Book("El Incal"));
        assertEquals("El Incal", library.getBookByPosition(0));
    }

    @DisplayName("Test that adding a book change properly the books list")
    @Test
    void testAddBookAtASpecificPosition() {
        library.addBook(new Book("A brave new world"));
        library.addBook(new Book("Fahrenheit 451"));

        library.addBookAtPosition(1, new Book("Utopia"));

        assertEquals("Utopia", library.getBooks().get(1).getTitle());
        assertEquals(3, library.getBooks().size());
    }

    @DisplayName("Test that remove a book correctly modify the booksList size")
    @Test

    void TestRemoveABookChangeListSize() {
        library.addBook(new Book("The Da Vinci code"));
        library.addBook(new Book("The Pillars of the Earth"));

        boolean removed = library.removeBookByTitle("The Da Vinci code");

        assertTrue(removed);
        assertEquals(1, library.getBooks().size());
        assertEquals("The Pillars of the Earth", library.getBooks().get(0).getTitle());
    }
    @DisplayName("Test that the booksList remains de same after adding or removing books")
    @Test

    void TestListRemainsSorted() {
        library.addBook(new Book("The prince"));
        library.addBook(new Book("Meditations"));
        library.addBook(new Book("Don Quijote"));

        List<Book> books = library.getBooks();

        assertEquals("Don Quijote", books.get(0).getTitle());
        assertEquals("Meditations", books.get(1).getTitle());
        assertEquals("The prince", books.get(2).getTitle());

        library.removeBookByTitle("Meditations");

        assertEquals("Don Quijote", books.get(0).getTitle());
        assertEquals("The prince", books.get(1).getTitle());
    }

}
