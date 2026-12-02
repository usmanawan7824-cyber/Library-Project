package ui;

import controller.LibraryManagementController;
import model.Book;
import model.LibraryMember;
import model.LoanableBook;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class LibraryDeskFrame extends JFrame {
    private final LibraryManagementController controller;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel content = new JPanel(cardLayout);
    private final Color navy = new Color(8, 31, 43);
    private final Color green = new Color(0, 103, 67);
    private final Color pale = new Color(241, 249, 244);
    private final Color line = new Color(220, 232, 224);
    private final DefaultTableModel bookModel = new DefaultTableModel(new String[]{"TITLE", "AUTHOR", "COLLECTION", "LOCATION", "STATUS"},0) {
        public boolean isCellEditable(int r,int c) { return false; }
    };
    private final DefaultTableModel memberModel = new DefaultTableModel(new String[]{"MEMBER", "EMAIL", "TYPE", "ACTIVE LOANS"},0) {
        public boolean isCellEditable(int r,int c) { return false; }
    };
    private final DefaultTableModel activityModel = new DefaultTableModel(new String[]{"RECENT CIRCULATION ACTIVITY"},0) {
        public boolean isCellEditable(int r,int c) { return false; }
    };
    private JLabel availableValue, loanValue, memberValue, catalogValue, recordValue;
    private JLabel circulationAvailableValue, circulationLoanValue, circulationMemberValue;
    private JTextField searchField;
    private JComboBox<String> memberChoice, bookChoice;

    public LibraryDeskFrame(LibraryManagementController controller) {
        this.controller=controller;
        setTitle("Library Desk | Campus Library");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1050,700));
        setSize(1220,790);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(buildSidebar(),BorderLayout.WEST);
        JPanel right=new JPanel(new BorderLayout()); right.setBackground(pale);
        right.add(buildTopbar(),BorderLayout.NORTH);
        addPages(); right.add(content,BorderLayout.CENTER);
        getContentPane().add(right,BorderLayout.CENTER);
        refreshAll();
    }

    private JPanel buildSidebar() {
        JPanel side=new JPanel(); side.setBackground(navy); side.setPreferredSize(new Dimension(205,0));
        side.setBorder(new EmptyBorder(18,14,18,14)); side.setLayout(new BoxLayout(side,BoxLayout.Y_AXIS));
        JLabel brand=new JLabel("▥  Library Desk"); brand.setForeground(Color.WHITE); brand.setFont(new Font("Serif",Font.BOLD,22));
        JLabel sub=new JLabel("     CAMPUS LIBRARY"); sub.setForeground(new Color(151,177,184)); sub.setFont(new Font("SansSerif",Font.PLAIN,9));
        side.add(brand); side.add(sub); side.add(Box.createVerticalStrut(38));
        JLabel workspace=new JLabel("W O R K S P A C E"); workspace.setForeground(new Color(117,151,161)); workspace.setFont(new Font("SansSerif",Font.BOLD,9)); side.add(workspace); side.add(Box.createVerticalStrut(12));
        addNav(side,"▦   Overview","Overview"); addNav(side,"▤   Catalog","Catalog"); addNav(side,"♙   Members","Members"); addNav(side,"⇄   Circulation","Circulation"); addNav(side,"◷   Activity","Activity");
        side.add(Box.createVerticalGlue());
        JPanel status=new JPanel(); status.setBackground(new Color(20,49,62)); status.setBorder(new EmptyBorder(14,10,14,10)); status.setLayout(new BoxLayout(status,BoxLayout.Y_AXIS));
        JLabel open=new JLabel("● Reading room open"); open.setForeground(new Color(190,237,209)); open.setFont(new Font("SansSerif",Font.BOLD,11));
        JLabel location=new JLabel("⌖  Main campus · North wing"); location.setForeground(new Color(150,175,183)); location.setFont(new Font("SansSerif",Font.PLAIN,10));
        JLabel desk=new JLabel("Desk status                         Ready"); desk.setForeground(new Color(150,210,174)); desk.setFont(new Font("SansSerif",Font.PLAIN,10));
        status.add(open); status.add(Box.createVerticalStrut(8)); status.add(location); status.add(Box.createVerticalStrut(18)); status.add(desk); side.add(status);
        return side;
    }
    private void addNav(JPanel side,String label,String page) {
        JButton b=new JButton(label); b.setAlignmentX(Component.LEFT_ALIGNMENT); b.setMaximumSize(new Dimension(180,38)); b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setForeground(Color.WHITE); b.setBackground(new Color(20,49,62)); b.setBorder(new EmptyBorder(8,10,8,8)); b.setFocusPainted(false); b.setFont(new Font("SansSerif",Font.BOLD,12));
        b.addActionListener(e->{cardLayout.show(content,page); if(page.equals("Circulation")) refreshChoices();});
        side.add(b); side.add(Box.createVerticalStrut(5));
    }
    private JPanel buildTopbar() {
        JPanel top=new JPanel(new BorderLayout()); top.setBackground(Color.WHITE); top.setBorder(new EmptyBorder(12,28,12,28));
        JLabel crumb=new JLabel("North campus   ›   Library Desk"); crumb.setForeground(new Color(80,101,111)); crumb.setFont(new Font("SansSerif",Font.PLAIN,11));
        JLabel date=new JLabel("▦  WED · 02 DEC 2026     •  Desk open"); date.setForeground(new Color(50,82,70)); date.setFont(new Font("SansSerif",Font.BOLD,10)); top.add(crumb,BorderLayout.WEST); top.add(date,BorderLayout.EAST); return top;
    }
    private void addPages() {
        content.add(buildOverview(),"Overview"); content.add(buildCatalog(),"Catalog"); content.add(buildMembers(),"Members"); content.add(buildCirculation(),"Circulation"); content.add(buildActivity(),"Activity");
    }
    private JPanel page(String eyebrow,String title,String subtitle) {
        JPanel p=new JPanel(new BorderLayout(0,18)); p.setBackground(pale); p.setBorder(new EmptyBorder(25,30,25,30));
        JPanel head=new JPanel(); head.setOpaque(false); head.setLayout(new BoxLayout(head,BoxLayout.Y_AXIS));
        JLabel small=new JLabel(eyebrow.toUpperCase()); small.setForeground(green); small.setFont(new Font("SansSerif",Font.BOLD,9));
        JLabel h=new JLabel(title); h.setForeground(new Color(17,43,53)); h.setFont(new Font("Serif",Font.BOLD,30));
        JLabel s=new JLabel(subtitle); s.setForeground(new Color(102,122,128)); s.setFont(new Font("SansSerif",Font.PLAIN,11));
        head.add(small); head.add(Box.createVerticalStrut(4)); head.add(h); head.add(Box.createVerticalStrut(3)); head.add(s); p.add(head,BorderLayout.NORTH); return p;
    }
    private JPanel buildOverview() {
        JPanel p=page("Library management","Good morning, librarian","Your reading room, at a glance.");
        JPanel body=new JPanel(new BorderLayout(0,14)); body.setOpaque(false);
        JPanel stats=new JPanel(new GridLayout(1,4,12,0)); stats.setOpaque(false);
        catalogValue=stat(stats,"Books in catalog"); availableValue=stat(stats,"Available today"); loanValue=stat(stats,"Active loans"); memberValue=stat(stats,"Members");
        body.add(stats,BorderLayout.NORTH);
        JPanel lower=new JPanel(new GridLayout(1,2,14,0)); lower.setOpaque(false);
        lower.add(featureCard()); lower.add(quickActions()); body.add(lower,BorderLayout.CENTER); p.add(body,BorderLayout.CENTER); return p;
    }
    private JLabel stat(JPanel parent,String label) {
        JPanel card=cardPanel(); card.setLayout(new BoxLayout(card,BoxLayout.Y_AXIS)); JLabel l=new JLabel(label); l.setFont(new Font("SansSerif",Font.PLAIN,11)); l.setForeground(new Color(94,117,119));
        JLabel value=new JLabel("0"); value.setFont(new Font("Serif",Font.BOLD,29)); value.setForeground(new Color(18,47,57)); card.add(l); card.add(Box.createVerticalStrut(8)); card.add(value); parent.add(card); return value;
    }
    private JPanel featureCard() {
        JPanel f=new JPanel(new BorderLayout(8,8)); f.setBackground(green); f.setBorder(new EmptyBorder(25,25,25,25));
        JLabel tag=new JLabel("T H E   R E A D I N G   R O O M"); tag.setForeground(new Color(194,235,210)); tag.setFont(new Font("SansSerif",Font.BOLD,9));
        JLabel title=new JLabel("Make room for the next good read."); title.setForeground(Color.WHITE); title.setFont(new Font("Serif",Font.BOLD,24));
        JLabel desc=new JLabel("Four titles are ready to help someone find a story."); desc.setForeground(new Color(211,239,222)); desc.setFont(new Font("SansSerif",Font.PLAIN,11));
        JButton browse=button("Browse catalog  →"); browse.addActionListener(e->cardLayout.show(content,"Catalog"));
        JPanel text=new JPanel(); text.setOpaque(false); text.setLayout(new BoxLayout(text,BoxLayout.Y_AXIS)); text.add(tag); text.add(Box.createVerticalStrut(24)); text.add(title); text.add(Box.createVerticalStrut(8)); text.add(desc); text.add(Box.createVerticalStrut(20)); text.add(browse);
        f.add(text,BorderLayout.CENTER); return f;
    }
    private JPanel quickActions() {
        JPanel q=cardPanel(); q.setLayout(new BoxLayout(q,BoxLayout.Y_AXIS)); JLabel title=new JLabel("Quick actions"); title.setFont(new Font("Serif",Font.BOLD,22)); q.add(title); q.add(Box.createVerticalStrut(16));
        JButton issue=actionButton("＋   Issue a book","Start a new 14-day loan"); issue.addActionListener(e->{cardLayout.show(content,"Circulation");refreshChoices();});
        JButton find=actionButton("⌕   Find a title","Search the book catalog"); find.addActionListener(e->cardLayout.show(content,"Catalog"));
        JButton members=actionButton("♙   View members","Browse registered readers"); members.addActionListener(e->cardLayout.show(content,"Members"));
        q.add(issue); q.add(Box.createVerticalStrut(8)); q.add(find); q.add(Box.createVerticalStrut(8)); q.add(members); return q;
    }
    private JButton actionButton(String title,String subtitle) { JButton b=new JButton("<html><b>"+title+"</b><br><span style='color:#71858a'>"+subtitle+"</span></html>"); b.setHorizontalAlignment(SwingConstants.LEFT); b.setBackground(Color.WHITE); b.setBorder(new EmptyBorder(10,8,10,8)); b.setFocusPainted(false); return b; }
    private JPanel buildCatalog() {
        JPanel p=page("Library management","Book catalog","Find a title, check its shelf, or start a loan.");
        JPanel panel=cardPanel(); panel.setLayout(new BorderLayout(0,14));
        JPanel tools=new JPanel(new BorderLayout(10,0)); tools.setOpaque(false); searchField=new JTextField(); searchField.setPreferredSize(new Dimension(280,34)); searchField.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line),new EmptyBorder(5,10,5,10))); searchField.setToolTipText("Search title, author or ID");
        JButton search=button("Search"); search.addActionListener(e->filterBooks()); tools.add(searchField,BorderLayout.CENTER); tools.add(search,BorderLayout.EAST); panel.add(tools,BorderLayout.NORTH);
        JTable table=new JTable(bookModel); styleTable(table); panel.add(new JScrollPane(table),BorderLayout.CENTER); p.add(panel,BorderLayout.CENTER); return p;
    }
    private JPanel buildMembers() {
        JPanel p=page("Library management","Library members","The people who make this library a community.");
        JPanel panel=cardPanel(); panel.setLayout(new BorderLayout(0,14)); JLabel banner=new JLabel("REGISTERED READERS     ·     A small community of curious minds."); banner.setForeground(green); banner.setFont(new Font("Serif",Font.BOLD,18)); panel.add(banner,BorderLayout.NORTH);
        JTable table=new JTable(memberModel); styleTable(table); panel.add(new JScrollPane(table),BorderLayout.CENTER); p.add(panel,BorderLayout.CENTER); return p;
    }
    private JPanel buildCirculation() {
        JPanel p=page("Library management","Circulation desk","Issue and return books with a clear record.");
        JPanel body=new JPanel(new GridLayout(1,2,15,0)); body.setOpaque(false);
        JPanel form=cardPanel(); form.setLayout(new BoxLayout(form,BoxLayout.Y_AXIS)); JLabel h=new JLabel("Issue a book"); h.setFont(new Font("Serif",Font.BOLD,22)); form.add(h); form.add(Box.createVerticalStrut(16));
        form.add(fieldLabel("Member")); memberChoice=new JComboBox<>(); memberChoice.setMaximumSize(new Dimension(Integer.MAX_VALUE,36)); form.add(memberChoice); form.add(Box.createVerticalStrut(12));
        form.add(fieldLabel("Book")); bookChoice=new JComboBox<>(); bookChoice.setMaximumSize(new Dimension(Integer.MAX_VALUE,36)); form.add(bookChoice); form.add(Box.createVerticalStrut(14));
        JLabel period=new JLabel("▣   Standard loan period                                      14 days"); period.setOpaque(true); period.setBackground(pale); period.setBorder(new EmptyBorder(12,10,12,10)); period.setMaximumSize(new Dimension(Integer.MAX_VALUE,42)); form.add(period); form.add(Box.createVerticalStrut(14));
        JButton issue=button("Record issue"); issue.addActionListener(e->issueSelected()); form.add(issue); form.add(Box.createVerticalStrut(12));
        JButton ret=button("Return selected book"); ret.addActionListener(e->returnSelected()); form.add(ret);
        JPanel glance=cardPanel(); glance.setLayout(new BoxLayout(glance,BoxLayout.Y_AXIS)); JLabel gl=new JLabel("AT A GLANCE"); gl.setForeground(green); gl.setFont(new Font("SansSerif",Font.BOLD,9)); glance.add(gl); glance.add(Box.createVerticalStrut(15));
        circulationAvailableValue=bigMetric(glance,"Available titles"); circulationLoanValue=bigMetric(glance,"Active loans"); circulationMemberValue=bigMetric(glance,"Registered members");
        JLabel note=new JLabel("Reference books are reserved for use inside the reading room."); note.setForeground(new Color(151,105,24)); note.setFont(new Font("SansSerif",Font.PLAIN,10)); note.setBorder(new EmptyBorder(15,0,0,0)); glance.add(note);
        body.add(form); body.add(glance); p.add(body,BorderLayout.CENTER); return p;
    }
    private JLabel bigMetric(JPanel panel,String label) { JLabel v=new JLabel("0"); v.setFont(new Font("Serif",Font.BOLD,28)); panel.add(v); JLabel l=new JLabel(label); l.setForeground(new Color(102,122,128)); l.setFont(new Font("SansSerif",Font.PLAIN,10)); panel.add(l); panel.add(Box.createVerticalStrut(12)); return v; }
    private JPanel buildActivity() {
        JPanel p=page("Library management","Recent activity","A concise record of loans and returns.");
        JPanel panel=cardPanel(); panel.setLayout(new BorderLayout(0,12)); JLabel title=new JLabel("Every handoff, accounted for."); title.setFont(new Font("Serif",Font.BOLD,22)); panel.add(title,BorderLayout.NORTH);
        JTable table=new JTable(activityModel); styleTable(table); panel.add(new JScrollPane(table),BorderLayout.CENTER); recordValue=new JLabel("0 records"); recordValue.setForeground(new Color(100,120,125)); panel.add(recordValue,BorderLayout.SOUTH); p.add(panel,BorderLayout.CENTER); return p;
    }
    private JLabel fieldLabel(String s) { JLabel l=new JLabel(s); l.setFont(new Font("SansSerif",Font.BOLD,11)); l.setForeground(new Color(50,73,78)); return l; }
    private JPanel cardPanel() { JPanel p=new JPanel(); p.setBackground(Color.WHITE); p.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line),new EmptyBorder(18,18,18,18))); return p; }
    private JButton button(String text) { JButton b=new JButton(text); b.setBackground(green); b.setForeground(Color.WHITE); b.setFocusPainted(false); b.setBorder(new EmptyBorder(9,14,9,14)); b.setFont(new Font("SansSerif",Font.BOLD,11)); return b; }
    private void styleTable(JTable table) { table.setRowHeight(36); table.setFont(new Font("SansSerif",Font.PLAIN,11)); table.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,10)); table.getTableHeader().setBackground(pale); table.setGridColor(line); }
    private void refreshAll() {
        bookModel.setRowCount(0); for(Book b:controller.getBooks()) bookModel.addRow(new Object[]{b.getTitle(),b.getAuthor(),b.getCategory(),locationOf(b),b.getStatus()});
        memberModel.setRowCount(0); for(LibraryMember m:controller.getMembers()) memberModel.addRow(new Object[]{m.getName(),m.getEmail(),m.getMemberType(),controller.getActiveLoanCountForMember(m.getMemberId())+" active loans"});
        activityModel.setRowCount(0); for(String entry:controller.getHistoryEntries()) activityModel.addRow(new Object[]{entry});
        if(catalogValue!=null) catalogValue.setText(String.valueOf(controller.getBooks().size()));
        if(availableValue!=null) availableValue.setText(String.valueOf(controller.countAvailableBooks()));
        if(loanValue!=null) loanValue.setText(String.valueOf(controller.getActiveLoanCount()));
        if(memberValue!=null) memberValue.setText(String.valueOf(controller.getMembers().size()));
        if(circulationAvailableValue!=null) circulationAvailableValue.setText(String.valueOf(controller.countAvailableBooks()));
        if(circulationLoanValue!=null) circulationLoanValue.setText(String.valueOf(controller.getActiveLoanCount()));
        if(circulationMemberValue!=null) circulationMemberValue.setText(String.valueOf(controller.getMembers().size()));
        if(recordValue!=null) recordValue.setText(controller.getHistoryCount()+" records");
        refreshChoices();
    }
    private String locationOf(Book b) { if (b instanceof LoanableBook) return ((LoanableBook)b).getShelfNumber(); return b.getCategory().equalsIgnoreCase("Reference") ? "Reading hall" : "Main shelf"; }
    private void filterBooks() {
        String q=searchField.getText().trim().toLowerCase(); bookModel.setRowCount(0);
        for(Book b:controller.getBooks()) if(q.isEmpty()||b.getTitle().toLowerCase().contains(q)||b.getAuthor().toLowerCase().contains(q)||String.valueOf(b.getBookId()).contains(q)) bookModel.addRow(new Object[]{b.getTitle(),b.getAuthor(),b.getCategory(),locationOf(b),b.getStatus()});
    }
    private void refreshChoices() {
        if(memberChoice!=null) { memberChoice.removeAllItems(); for(LibraryMember m:controller.getMembers()) memberChoice.addItem(m.getMemberId()+" - "+m.getName()); }
        if(bookChoice!=null) { bookChoice.removeAllItems(); for(Book b:controller.getBooks()) if(b.canBeIssued()) bookChoice.addItem(b.getBookId()+" - "+b.getTitle()); }
    }
    private int selectedId(JComboBox<String> box) { String s=(String)box.getSelectedItem(); if(s==null) return -1; return Integer.parseInt(s.substring(0,s.indexOf(" - "))); }
    private void issueSelected() {
        if(memberChoice.getSelectedItem()==null||bookChoice.getSelectedItem()==null) { JOptionPane.showMessageDialog(this,"Select a member and an available book."); return; }
        String result=controller.issueBook(selectedId(memberChoice),selectedId(bookChoice)); JOptionPane.showMessageDialog(this,result); refreshAll();
    }
    private void returnSelected() {
        String value=JOptionPane.showInputDialog(this,"Enter the ID of the issued book:"); if(value==null||value.trim().isEmpty()) return;
        try { int id=Integer.parseInt(value.trim()); String days=JOptionPane.showInputDialog(this,"Overdue days (0 if on time):","0"); if(days==null)return; JOptionPane.showMessageDialog(this,controller.returnBook(id,Integer.parseInt(days.trim()))); refreshAll(); }
        catch(NumberFormatException ex) { JOptionPane.showMessageDialog(this,"Please enter a valid number."); }
    }
}
