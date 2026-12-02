package main;
import javax.swing.SwingUtilities;
import controller.LibraryManagementController;
import model.Book;
import model.DigitalLoanableBook;
import model.LoanableBook;
import model.ReferenceBook;
import model.LibraryMember;
import repository.memory.InMemoryBookRepository;
import repository.memory.InMemoryMemberRepository;
import ui.LibraryDeskFrame;
public class Main {
    public static void main(String[] args) {
        Book[] books={
            new LoanableBook(101,"Object Oriented Programming","Ali","Computer Science",14,"A-01",true),
            new LoanableBook(102,"Data Structures","Ahmed","Computer Science",14,"A-02",true),
            new ReferenceBook(103,"Encyclopedia","Khan","Reference","Reading Hall","General",false),
            new LoanableBook(104,"Database Systems","Sara","Computer Science",14,"B-04",true),
            new DigitalLoanableBook(105,"Java Fundamentals (Digital)","Oracle","Computer Science",14,"Digital",false,true)
        };
        LibraryMember[] members={new LibraryMember(1,"Usman","usman@email.com","Student"),new LibraryMember(2,"Ayesha","ayesha@email.com","Faculty")};
        LibraryManagementController controller=new LibraryManagementController(new InMemoryBookRepository(books),new InMemoryMemberRepository(members));
        SwingUtilities.invokeLater(() -> new LibraryDeskFrame(controller).setVisible(true));
    }
}
