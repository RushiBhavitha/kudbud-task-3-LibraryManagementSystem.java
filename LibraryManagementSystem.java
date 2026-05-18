import java.util.ArrayList;
import java.util.Scanner;

class Book {

    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void displayBook() {
        System.out.println("Title : " + title);
        System.out.println("Author: " + author);
        System.out.println("----------------------");
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    books.add(new Book(title, author));

                    System.out.println("Book Added Successfully!");
                    break;

                case 2:

                    if(books.isEmpty()) {
                        System.out.println("No books available!");
                    } else {

                        System.out.println("\n===== BOOK LIST =====");

                        for(Book b : books) {
                            b.displayBook();
                        }
                    }
                    break;

                case 3:

                    System.out.print("Enter Book Title to Search: ");
                    String searchTitle = sc.nextLine();

                    boolean found = false;

                    for(Book b : books) {

                        if(b.title.equalsIgnoreCase(searchTitle)) {

                            System.out.println("\nBook Found:");
                            b.displayBook();
                            found = true;
                        }
                    }

                    if(!found) {
                        System.out.println("Book not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Book Title to Remove: ");
                    String removeTitle = sc.nextLine();

                    boolean removed = books.removeIf(book ->
                            book.title.equalsIgnoreCase(removeTitle));

                    if(removed) {
                        System.out.println("Book Removed Successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }

                    break;

                case 5:

                    System.out.println("Exiting Library System...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while(choice != 5);

        sc.close();
    }
}