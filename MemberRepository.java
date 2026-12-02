package repository;
import java.util.List;
import model.LibraryMember;
public interface MemberRepository {
    List<LibraryMember> findAll();
    LibraryMember findById(int id);
}
