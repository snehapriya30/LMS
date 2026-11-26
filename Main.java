
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student");
            System.out.println("5. Register Faculty");
            System.out.println("6. Display All Members");
            System.out.println("7. Search Member");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. Display Issued Books");
            System.out.println("11. Generate Library Report");
            System.out.println("12. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Copies: ");
                    int copies = sc.nextInt();

                    if (id <= 0 || copies < 0) {
                        System.out.println("Invalid Input!");
                        break;
                    }

                    library.addBook(new Book(
                        id, name, author, category, copies));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    library.searchBook(sc.nextInt());
                    break;

                case 4:

                    System.out.print("Student Name: ");
                    String sName = sc.nextLine();

                    System.out.print("Contact: ");
                    String sContact = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Year: ");
                    int year = sc.nextInt();

                    library.registerStudent(
                        sName, sContact, dept, year);
                    break;

                case 5:

                    System.out.print("Faculty Name: ");
                    String fName = sc.nextLine();

                    System.out.print("Contact: ");
                    String fContact = sc.nextLine();

                    System.out.print("Department: ");
                    String fDept = sc.nextLine();

                    System.out.print("Designation: ");
                    String designation = sc.nextLine();

                    library.registerFaculty(
                        fName, fContact, fDept, designation);
                    break;

                case 6:
                    library.displayMembers();
                    break;

                case 7:
                    System.out.print("Enter Member ID: ");
                    library.searchMember(sc.nextInt());
                    break;

                case 8:

                    System.out.print("Member ID: ");
                    int memberId = sc.nextInt();

                    System.out.print("Book ID: ");
                    int bookId = sc.nextInt();

                    library.issueBook(bookId, memberId);
                    break;

                case 9:

                    System.out.print("Member ID: ");
                    int returnMemberId = sc.nextInt();

                    System.out.print("Book ID: ");
                    int returnBookId = sc.nextInt();

                    library.returnBook(
                        returnBookId, returnMemberId);
                    break;

                case 10:

                    System.out.println("1. All Records");
                    System.out.println("2. Active Records Only");

                    int option = sc.nextInt();

                    if (option == 1) {
                        library.displayIssuedBooks(false);
                    } else if (option == 2) {
                        library.displayIssuedBooks(true);
                    } else {
                        System.out.println("Invalid Option!");
                    }
                    break;

                case 11:
                    library.generateReport();
                    break;

                case 12:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 12);

        sc.close();
    }
}
