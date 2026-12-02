package service;
import java.util.ArrayList;
import java.util.List;
import model.Book;
import model.BookIssue;
import model.BookReturn;
public class LoanService {
    private final BookCatalog catalog;
    private final MemberRegistry members;
    private final List<BookIssue> issues = new ArrayList<>();
    private final List<BookReturn> returns = new ArrayList<>();
    private int nextIssueId=1, nextReturnId=1;
    public LoanService(BookCatalog catalog, MemberRegistry members) { this.catalog=catalog; this.members=members; }
    public String issue(int memberId, int bookId) {
        if (!members.isRegistered(memberId)) return "Member not found. Issue cancelled.";
        Book book=catalog.findById(bookId);
        if (book==null) return "Book not found. Issue cancelled.";
        if (!book.canBeIssued()) return "This book is unavailable or reserved for the reading room.";
        book.updateStatus("Issued");
        issues.add(new BookIssue(nextIssueId++,bookId,memberId,"Today","After 14 days"));
        return "Book issued successfully.";
    }
    public String returnBook(int bookId, int lateDays) {
        Book book=catalog.findById(bookId);
        if (book==null) return "Book not found.";
        if (!"Issued".equalsIgnoreCase(book.getStatus())) return "Book is not currently issued.";
        BookIssue active=null;
        for(int i=issues.size()-1;i>=0;i--) {
            BookIssue candidate=issues.get(i);
            if(candidate.getBookId()==bookId && !wasReturned(candidate.getIssueId())) { active=candidate; break; }
        }
        if(active==null) return "Active issue record not found.";
        double fine=lateDays>0?active.calculateFine(lateDays):0.0;
        BookReturn returned=new BookReturn(nextReturnId++,active.getIssueId(),"Today");
        returned.setFineAmount(fine); returns.add(returned); book.updateStatus("Available");
        return String.format("Book returned successfully. Fine: Rs. %.2f",fine);
    }
    private boolean wasReturned(int issueId) {
        for(BookReturn item:returns) if(item.getIssueId()==issueId) return true; return false;
    }
    public List<BookIssue> getIssues() { return new ArrayList<>(issues); }
    public List<BookReturn> getReturns() { return new ArrayList<>(returns); }
    public int getActiveLoanCount() { return issues.size()-returns.size(); }
    public int getActiveLoanCountForMember(int memberId) {
        int count=0;
        for (BookIssue issue : issues) {
            if (issue.getMemberId()==memberId && !wasReturned(issue.getIssueId())) count++;
        }
        return count;
    }
}
