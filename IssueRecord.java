
import java.time.LocalDate;

public class IssueRecord {

    private int memberId;
    private int bookId;
    private String bookName;

    private LocalDate issueDate;
    private LocalDate returnDate;

    private boolean active;

    public IssueRecord(int memberId,int bookId,String bookName) {

        this.memberId = memberId;
        this.bookId = bookId;
        this.bookName = bookName;

        issueDate = LocalDate.now();
        active = true;
    }

    public int getMemberId() {
        return memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isActive() {
        return active;
    }

    public void returnBook() {
        active = false;
        returnDate = LocalDate.now();
    }

    public void displayRecord() {

        System.out.println("Member ID: " + memberId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Issue Date: " + issueDate);

        System.out.println("Return Date: " +
            (returnDate == null ? "Not Returned" : returnDate));

        System.out.println("Status: " +
            (active ? "Issued" : "Returned"));
    }
}
