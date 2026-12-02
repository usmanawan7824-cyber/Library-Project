package service;
import java.util.ArrayList;
import java.util.List;
import model.BookIssue;
import model.BookReturn;
public class BorrowingHistory {
    private final LoanService loans;
    public BorrowingHistory(LoanService loans) { this.loans=loans; }
    public List<String> getEntries() {
        List<String> result=new ArrayList<>();
        for(BookIssue issue:loans.getIssues()) result.add("Issued book #"+issue.getBookId()+" to member #"+issue.getMemberId()+" • Due: "+issue.getDueDate());
        for(BookReturn returned:loans.getReturns()) result.add("Returned issue #"+returned.getIssueId()+" • Fine: Rs. "+returned.getFineAmount());
        return result;
    }
    public int getRecordCount() { return loans.getIssues().size()+loans.getReturns().size(); }
}
