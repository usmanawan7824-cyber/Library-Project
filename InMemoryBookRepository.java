package repository.memory;
import java.util.ArrayList;
import java.util.List;
import repository.BookRepository;
import model.Book;
public class InMemoryBookRepository implements BookRepository {
    private final List<Book> books = new ArrayList<>();
    public InMemoryBookRepository(Book[] initialBooks) {
        for (Book book : initialBooks) if (book != null) books.add(book);
    }
    public List<Book> findAll() { return new ArrayList<>(books); }
    public Book findById(int id) {
        for (Book book : books) if (book.getBookId() == id) return book;
        return null;
    }
    public void save(Book book) {
        Book old = findById(book.getBookId());
        if (old == null) books.add(book);
        else books.set(books.indexOf(old), book);
    }
}
