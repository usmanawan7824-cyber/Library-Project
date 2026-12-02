package service;
import java.util.List;
import repository.MemberRepository;
import model.LibraryMember;
public class MemberRegistry {
    private final MemberRepository members;
    public MemberRegistry(MemberRepository members) { this.members = members; }
    public List<LibraryMember> getAllMembers() { return members.findAll(); }
    public LibraryMember findById(int id) { return members.findById(id); }
    public boolean isRegistered(int id) { return findById(id) != null; }
}
