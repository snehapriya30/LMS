
public class Book {

    private int bookId;
    private String bookName;
    private String author;
    private String category;
    private int availableCopies;

    public Book(int bookId, String bookName,
                String author, String category,
                int availableCopies) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;

        setAvailableCopies(availableCopies);
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int copies) {

        if (copies >= 0) {
            availableCopies = copies;
        } else {
            throw new IllegalArgumentException(
                "Copies cannot be negative");
        }
    }

    public void displayBook() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Category: " + category);
        System.out.println("Available Copies: " +availableCopies);
    }
}
