package ra.ss12thuchanh.repository;

import ra.ss12thuchanh.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
