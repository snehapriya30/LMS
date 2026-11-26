
import java.util.*;

public class Library extends LibraryOperations {

    private ArrayList<Book> books = new ArrayList<>();

    private ArrayList<LibraryMember> members =new ArrayList<>();

    private HashMap<Integer, Book> bookMap =new HashMap<>();

    private LinkedHashMap<Integer, IssueRecord> issueRecords = new LinkedHashMap<>();

    private HashSet<Integer> issuedBookIds =new HashSet<>();

    private int nextMemberId = 1001;
    private int nextRecordId = 1;
    
@Override
public void addBook(Book book) {

    if (bookMap.containsKey(book.getBookId())) {
        System.out.println("Duplicate Book ID!");
        return;
    }

    books.add(book);
    bookMap.put(book.getBookId(), book);

    System.out.println("Book Added Successfully!");
}

@Override
public void displayBooks() {

    if (books.isEmpty()) {
        System.out.println("No Books Available!");
        return;
    }

    for (Book book : books) {
        book.displayBook();
        System.out.println("--------------------");
    }

    System.out.println("Total Books: " + books.size());
}

public void searchBook(int id) {

    Book book = bookMap.get(id);

    if (book != null) {
        book.displayBook();
    } else {
        System.out.println("Book Not Found!");
    }
}

public void registerStudent(String name,String contact,String department,int year) {

    LibraryMember student = new Student(
        nextMemberId++, name, contact, department, year);

    members.add(student);

    System.out.println("Student Registered Successfully!");
    System.out.println("Member ID: " + student.getMemberId());
}

public void registerFaculty(String name, String contact,String department,String designation) {

    LibraryMember faculty = new Faculty(
        nextMemberId++, name, contact,
        department, designation);

    members.add(faculty);

    System.out.println("Faculty Registered Successfully!");
    System.out.println("Member ID: " + faculty.getMemberId());
}

public void displayMembers() {

    if (members.isEmpty()) {
        System.out.println("No Members Registered!");
        return;
    }

    for (LibraryMember member : members) {
        member.displayMemberDetails();
    }
}

private LibraryMember findMember(int id) {

    for (LibraryMember member : members) {

        if (member.getMemberId() == id) {
            return member;
        }
    }

    return null;
}

public void searchMember(int id) {

    LibraryMember member = findMember(id);

    if (member != null) {
        member.displayMemberDetails();
    } else {
        System.out.println("Member Not Found!");
    }
}

@Override
public void issueBook(int bookId, int memberId) {

    LibraryMember member = findMember(memberId);
    Book book = bookMap.get(bookId);

    if (member == null) {
        System.out.println("Member Not Found!");
        return;
    }

    if (book == null) {
        System.out.println("Book Not Found!");
        return;
    }

    if (book.getAvailableCopies() <= 0) {
        System.out.println("No Copies Available!");
        return;
    }

    book.setAvailableCopies(
        book.getAvailableCopies() - 1);

    IssueRecord record = new IssueRecord(
        memberId, bookId, book.getBookName());

    issueRecords.put(nextRecordId++, record);

    issuedBookIds.add(bookId);

    System.out.println("Book Issued Successfully!");
    System.out.println("Member: " + member.getMemberName());
    System.out.println("Book: " + book.getBookName());
    System.out.println("Available Copies: " +book.getAvailableCopies());
}

@Override
public void returnBook(int bookId, int memberId) {

    Book book = bookMap.get(bookId);

    if (findMember(memberId) == null) {
        System.out.println("Member Not Found!");
        return;
    }

    if (book == null) {
        System.out.println("Book Not Found!");
        return;
    }

    IssueRecord activeRecord = null;

    for (IssueRecord record : issueRecords.values()) {

        if (record.getBookId() == bookId &&
            record.getMemberId() == memberId &&
            record.isActive()) {

            activeRecord = record;
            break;
        }
    }

    if (activeRecord == null) {
        System.out.println("No Active Issue Record!");
        return;
    }

    activeRecord.returnBook();

    book.setAvailableCopies(
        book.getAvailableCopies() + 1);

    boolean stillIssued = false;

    for (IssueRecord record : issueRecords.values()) {

        if (record.getBookId() == bookId &&
            record.isActive()) {

            stillIssued = true;
            break;
        }
    }

    if (!stillIssued) {
        issuedBookIds.remove(bookId);
    }

    System.out.println("Book Returned Successfully!");
}

public void displayIssuedBooks(boolean activeOnly) {

    boolean found = false;

    for (IssueRecord record : issueRecords.values()) {

        if (!activeOnly || record.isActive()) {

            record.displayRecord();
            found = true;

            System.out.println("--------------------");
        }
    }

    if (!found) {
        System.out.println("No Issue Records Found!");
    }
}


public void generateReport() {

    int totalCopies = 0;
    int activeIssues = 0;
    int unavailableBooks = 0;

    for (Book book : books) {

        totalCopies += book.getAvailableCopies();

        if (book.getAvailableCopies() == 0) {
            unavailableBooks++;
        }
    }

    for (IssueRecord record : issueRecords.values()) {

        if (record.isActive()) {
            activeIssues++;
        }
    }

    System.out.println("\n===== LIBRARY REPORT =====");

    System.out.println("Total Books: " + books.size());

    System.out.println("Total Members: " + members.size());

    System.out.println("Active Issues: " + activeIssues);

    System.out.println("Available Copies: " + totalCopies);

    System.out.println("Unavailable Books: " + unavailableBooks);
}
}

