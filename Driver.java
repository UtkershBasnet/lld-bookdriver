import java.io.*;
import java.util.*;

public class Driver {
    public static void main(String[] args) {
        System.out.println("Fetching book records from dataset...");
        List<Book> books = DatasetReader.readBooks("data.csv");
        BookService service = new BookService(books);

        System.out.println("\nBooks successfully loaded: " + service.getTotalBooks());

        Scanner sc = new Scanner(System.in);

        while (true) {
            showMenu();
            System.out.print("Choose an option (1–7): ");

            try {
                int option = sc.nextInt();
                sc.nextLine(); // clear newline character

                switch (option) {
                    case 1: {
                        // API 1: Total number of books for an author
                        System.out.print("Enter author name: ");
                        String authorName = sc.nextLine();
                        int total = service.countBooksByAuthor(authorName);
                        System.out.println(authorName + " has written " + total + " book(s).");
                        break;
                    }
                    case 2: {
                        // API 2: Display all authors
                        service.printAllAuthors();
                        break;
                    }
                    case 3: {
                        // API 3: List all book titles by a given author
                        System.out.print("Enter author name: ");
                        String name = sc.nextLine();
                        service.printBookTitlesByAuthor(name);
                        break;
                    }
                    case 4: {
                        // API 4: Retrieve books with a particular rating
                        System.out.print("Enter rating value (e.g., 4.7): ");
                        double rate = sc.nextDouble();
                        sc.nextLine();
                        service.printBooksByRating(rate);
                        break;
                    }
                    case 5: {
                        // API 5: Get all books and their prices by author
                        System.out.print("Enter author name: ");
                        String auth = sc.nextLine();
                        service.printBookPricesByAuthor(auth);
                        break;
                    }
                    case 6: {
                        // Show a preview of loaded dataset
                        System.out.println("\n--- Preview: First 5 Records ---");
                        int sampleSize = Math.min(5, books.size());
                        for (int i = 0; i < sampleSize; i++) {
                            books.get(i).printDetails();
                        }
                        break;
                    }
                    case 7: {
                        System.out.println("Exiting program. Have a great day!");
                        sc.close();
                        return;
                    }
                    default:
                        System.out.println("Invalid choice! Please select from 1 to 7.");
                }

                System.out.println("\nPress Enter to continue...");
                sc.nextLine();

            } catch (InputMismatchException ex) {
                System.out.println("Invalid input detected. Please enter a number.");
                sc.nextLine(); // discard wrong input
            } catch (Exception ex) {
                System.out.println("Unexpected error: " + ex.getMessage());
            }
        }
    }

    private static void showMenu() {
        String line = "=".repeat(45);
        System.out.println("\n" + line);
        System.out.println("         BOOK MANAGEMENT MENU");
        System.out.println(line);
        System.out.println("1. Count books by author");
        System.out.println("2. Display all authors");
        System.out.println("3. Display books by author");
        System.out.println("4. Search books by rating");
        System.out.println("5. Display book prices by author");
        System.out.println("6. Preview sample data");
        System.out.println("7. Exit program");
        System.out.println(line);
    }
}
