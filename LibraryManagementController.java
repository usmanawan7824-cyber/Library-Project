package controller;
import java.util.List;
import model.Book;
import model.LibraryMember;
import repository.BookRepository;
import repository.MemberRepository;
import service.BookCatalog;
import service.MemberRegistry;
import service.LoanService;
import service.BorrowingHistory;
public class LibraryManagementController {
    private final BookCatalog catalog;
    private final MemberRegistry members;
    private final LoanService loans;
    private final BorrowingHistory history;
    public LibraryManagementController(BookRepository books, MemberRepository members) {
        this.catalog=new BookCatalog(books); this.members=new MemberRegistry(members);
        this.loans=new LoanService(catalog,this.members); this.history=new BorrowingHistory(loans);
    }
    public List<Book> getBooks() { return catalog.getAllBooks(); }
    public List<LibraryMember> getMembers() { return members.getAllMembers(); }
    public Book findBook(int id) { return catalog.findById(id); }
    public Book searchBook(String text) { return catalog.findByTitle(text); }
    public int countAvailableBooks() { return catalog.countAvailable(); }
    public int getActiveLoanCount() { return loans.getActiveLoanCount(); }
    public int getActiveLoanCountForMember(int memberId) { return loans.getActiveLoanCountForMember(memberId); }
    public int getHistoryCount() { return history.getRecordCount(); }
    public List<String> getHistoryEntries() { return history.getEntries(); }
    public String issueBook(int memberId,int bookId) { return loans.issue(memberId,bookId); }
    public String returnBook(int bookId,int lateDays) { return loans.returnBook(bookId,lateDays); }
}
