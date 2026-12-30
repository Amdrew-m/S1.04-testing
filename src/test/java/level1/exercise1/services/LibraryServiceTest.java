package level1.exercise1.services;

import level1.exercise1.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryServiceTest {

    private  LibraryService libraryService;

    @BeforeEach
    void setUp(){
        libraryService = new LibraryService();
        Book book1 = new Book("La bella y la bestia");
        Book book2 = new Book("Dune");
        Book book3 = new Book("Matrix");
        libraryService.addBook(book1);
        libraryService.addBook(book2);
        libraryService.addBook(book3);
    }

    @Test
    void listIsNotNull(){
        assertNotNull(libraryService.getBookList());
    }

    @Test
    void sizeIsCorrect(){
        int bookList = libraryService.getBookList().size();
        assertEquals(3,bookList);
    }

    @Test
    void booksAreInExpectedPosition(){
       String title = libraryService.getBookList().get(0).getTitle();
       assertEquals("La bella y la bestia",title);
    }

    @Test
    void getTitleAtReturnsCorrectTitle(){
        String title = libraryService.getTitleAt(1);
        assertEquals("Dune",title);
    }

    @Test
    void addBookAtPlacesBookInPosition(){
        Book book4 = new Book("Eragon");
        libraryService.addBookAt(1,book4);
        String title = libraryService.getTitleAt(1);
        assertEquals("Eragon",title);
    }
    @Test
    void removeByTitleReducesSize(){
        libraryService.removeByTitle("Dune");
        int size = libraryService.getBookList().size();
        assertEquals(2,size);
    }

    @Test
    void getSortedBooksKeepsOriginalOrder(){
        List<Book> sortedBooks = libraryService.getSortedBooks();
        assertEquals("Dune",sortedBooks.get(0).getTitle());
        assertEquals("La bella y la bestia",libraryService.getTitleAt(0));
    }

    @Test
    void addBookDoesNotAllowDuplicates(){
        Book book4 = new Book("Dune");
        libraryService.addBook(book4);
        int size = libraryService.getBookList().size();
        assertEquals(3,size);
    }

    
}
