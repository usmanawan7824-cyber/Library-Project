package repository.memory;
import java.util.ArrayList;
import java.util.List;
import repository.MemberRepository;
import model.LibraryMember;
public class InMemoryMemberRepository implements MemberRepository {
    private final List<LibraryMember> members = new ArrayList<>();
    public InMemoryMemberRepository(LibraryMember[] initialMembers) {
        for (LibraryMember member : initialMembers) if (member != null) members.add(member);
    }
    public List<LibraryMember> findAll() { return new ArrayList<>(members); }
    public LibraryMember findById(int id) {
        for (LibraryMember member : members) if (member.getMemberId() == id) return member;
        return null;
    }
}
