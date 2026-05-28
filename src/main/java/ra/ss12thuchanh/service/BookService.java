package ra.ss12thuchanh.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.ss12thuchanh.entity.Book;
import ra.ss12thuchanh.exception.BookNotFoundException;
import ra.ss12thuchanh.repository.BookRepository;

import java.util.List;

@Service
@Slf4j
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> getAllBooks() {
        log.debug("Fetching all books");
        return repository.findAll();
    }

    public Book getBookById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
    }

    public Book createBook(Book book) {
        log.debug("Creating book: {}", book);
        return repository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Book existing = getBookById(id);
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setCategory(book.getCategory());
        existing.setQuantity(book.getQuantity());
        return repository.save(existing);
    }

    public Book patchBook(Long id, Book book) {
        Book existing = getBookById(id);
        if (book.getQuantity() != null) {
            existing.setQuantity(book.getQuantity());
        }
        return repository.save(existing);
    }

    public void deleteBook(Long id) {
        Book existing = getBookById(id);
        repository.delete(existing);
    }
}
