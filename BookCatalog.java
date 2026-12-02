package service;
import java.util.List;
import repository.BookRepository;
import model.Book;
public class BookCatalog {
    private final BookRepository books;
    public BookCatalog(BookRepository books) { this.books = books; }
    public List<Book> getAllBooks() { return books.findAll(); }
    public Book findById(int id) { return books.findById(id); }
    public Book findByTitle(String title) {
        for (Book book : books.findAll()) if (book.getTitle().toLowerCase().contains(title.toLowerCase())) return book;
        return null;
    }
    public int countAvailable() {
        int count=0; for (Book book : books.findAll()) if (book.checkAvailability()) count++; return count;
    }
}
