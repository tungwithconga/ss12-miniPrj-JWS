package ra.ss12thuchanh.service;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ra.ss12thuchanh.entity.Book;
import ra.ss12thuchanh.exception.BookNotFoundException;
import ra.ss12thuchanh.repository.BookRepository;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {

    @Mock
    private BookRepository repository;

    @InjectMocks
    private BookService service;

    public BookServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllBooks_returnList() {
        when(repository.findAll()).thenReturn(Arrays.asList(
                new Book(1L, "Book A", "Author A", "Category A", 10),
                new Book(2L, "Book B", "Author B", "Category B", 5)
        ));

        var result = service.getAllBooks();
        assertEquals(2, result.size());
    }

    @Test
    void getBookById_found() {
        Book book = new Book(1L, "Book A", "Author A", "Category A", 10);
        when(repository.findById(1L)).thenReturn(Optional.of(book));

        Book result = service.getBookById(1L);
        assertEquals("Book A", result.getTitle());
    }

    @Test
    void getBookById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> service.getBookById(99L));
    }

    @Test
    void createBook_success() {
        Book book = new Book(null, "Book C", "Author C", "Category C", 7);
        Book savedBook = new Book(3L, "Book C", "Author C", "Category C", 7);

        when(repository.save(book)).thenReturn(savedBook);

        Book result = service.createBook(book);
        assertEquals(3L, result.getId());
        verify(repository, times(1)).save(book);
    }

    @Test
    void deleteBook_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> service.deleteBook(99L));
        verify(repository, never()).delete(any(Book.class));
    }
}
