import java.util.Scanner;
import dao.BookDAO;
import model.Book;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BookDAO dao = new BookDAO();

        while(true) {

            System.out.println("\n===== Library Management System =====");

            System.out.println("1. View Books");
            System.out.println("2. Add Book");
            System.out.println("3. Find Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {

                case 1:

                    dao.viewBooks();
                    break;

                case 2:

                    System.out.print("Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Author: ");
                    String author = scanner.nextLine();

                    Book book =
                            new Book(title, author);

                    dao.addBook(book);

                    break;

                case 3:

                    System.out.print("Enter Book ID: ");

                    int searchId =
                            scanner.nextInt();

                    Book found =
                            dao.findBookById(searchId);

                    if(found != null) {

                        System.out.println(
                                found.getTitle()
                        );

                    } else {

                        System.out.println(
                                "Book not found!"
                        );
                    }

                    break;

                case 4:

                    System.out.print("Enter Book ID: ");

                    int deleteId =
                            scanner.nextInt();

                    dao.deleteBook(deleteId);

                    break;

                case 5:

                    System.out.print("Enter Book ID: ");

                    int issueId =
                            scanner.nextInt();

                    dao.issueBook(issueId);

                    break;

                case 6:

                    System.out.print("Enter Book ID: ");

                    int returnId =
                            scanner.nextInt();

                    dao.returnBook(returnId);

                    break;

                case 7:

                    System.out.println("Goodbye!");

                    scanner.close();

                    return;

                default:

                    System.out.println(
                            "Invalid Choice!"
                    );
            }
        }
    }
}