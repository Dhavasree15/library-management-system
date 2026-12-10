import model.Book;
import service.LibraryService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryService library = new LibraryService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add book");
            System.out.println("2. Add member");
            System.out.println("3. Issue book");
            System.out.println("4. Return book");
            System.out.println("5. Search book by title");
            System.out.println("6. List all books");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                continue;
            }

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Book id: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Title: ");
                        String title = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        library.addBook(id, title, author);
                        System.out.println("Book added.");
                    }
                    case 2 -> {
                        System.out.print("Member id: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        library.addMember(id, name);
                        System.out.println("Member added.");
                    }
                    case 3 -> {
                        System.out.print("Book id: ");
                        int bookId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Member id: ");
                        int memberId = Integer.parseInt(sc.nextLine().trim());
                        library.issueBook(bookId, memberId);
                        System.out.println("Book issued.");
                    }
                    case 4 -> {
                        System.out.print("Book id: ");
                        int bookId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Member id: ");
                        int memberId = Integer.parseInt(sc.nextLine().trim());
                        library.returnBook(bookId, memberId);
                        System.out.println("Book returned.");
                    }
                    case 5 -> {
                        System.out.print("Keyword: ");
                        List<Book> found = library.searchByTitle(sc.nextLine());
                        if (found.isEmpty()) System.out.println("No books found.");
                        else found.forEach(System.out::println);
                    }
                    case 6 -> library.getAllBooks().forEach(System.out::println);
                    case 0 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a valid number.");
            } catch (RuntimeException e)  {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}