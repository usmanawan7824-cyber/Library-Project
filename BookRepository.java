package repository;
import java.util.List;
import model.Book;
public interface BookRepository {
    List<Book> findAll();
    Book findById(int id);
    void save(Book book);
}
