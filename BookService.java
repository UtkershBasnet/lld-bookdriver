import java.util.*;

public class BookService {
    private List<Book> books;

    public BookService(List<Book> books) {
        this.books = new ArrayList<>(books);
    }

    public void printAllBooks() {
        System.out.println("\n--- List of Books ---");
        books.forEach(Book::printDetails);
    }

    public int getTotalBooks() {
        return books.size();
    }

    // 1. Count how many books are written by a specific author
    public int countBooksByAuthor(String author) {
        return (int) books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author.trim()))
                .count();
    }

    // 2. Get all unique authors from the dataset
    public List<String> getAllAuthors() {
        Set<String> authorSet = new HashSet<>();
        for (Book b : books) {
            authorSet.add(b.getAuthor());
        }
        return new ArrayList<>(authorSet);
    }

    // 3. Fetch titles of books written by a certain author
    public List<String> getBookTitlesByAuthor(String author) {
        List<String> titles = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author.trim())) {
                titles.add(b.getTitle());
            }
        }
        return titles;
    }

    // 4. Get all books with the exact given rating
    public List<Book> getBooksByRating(double rating) {
        List<Book> ratedBooks = new ArrayList<>();
        for (Book b : books) {
            if (Double.compare(b.getUserRating(), rating) == 0) {
                ratedBooks.add(b);
            }
        }
        return ratedBooks;
    }

    // 5. Return mapping of book titles and prices for a given author
    public Map<String, Double> getBooksAndPricesByAuthor(String author) {
        Map<String, Double> priceMap = new LinkedHashMap<>();
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author.trim())) {
                priceMap.put(b.getTitle(), b.getPrice());
            }
        }
        return priceMap;
    }

    // Print all authors in sorted order
    public void printAllAuthors() {
        List<String> authors = getAllAuthors();
        authors.sort(String::compareToIgnoreCase);
        System.out.println("\n--- Authors in Dataset ---");
        int index = 1;
        for (String a : authors) {
            System.out.println(index++ + ". " + a);
        }
        System.out.println("Number of authors: " + authors.size());
    }

    // Print titles of books for a particular author
    public void printBookTitlesByAuthor(String author) {
        List<String> titles = getBookTitlesByAuthor(author);
        if (titles.isEmpty()) {
            System.out.println("No titles available for: " + author);
        } else {
            System.out.println("\n--- Titles by " + author + " ---");
            int idx = 1;
            for (String t : titles) {
                System.out.println(idx++ + ". " + t);
            }
            System.out.println("Total titles: " + titles.size());
        }
    }

    // Print all books that have a certain rating
    public void printBooksByRating(double rating) {
        List<Book> ratedBooks = getBooksByRating(rating);
        if (ratedBooks.isEmpty()) {
            System.out.println("No books found with rating " + rating);
        } else {
            System.out.println("\n--- Books rated " + rating + " ---");
            int idx = 1;
            for (Book b : ratedBooks) {
                System.out.println(idx++ + ". " + b.getTitle() + " (by " + b.getAuthor() + ")");
            }
            System.out.println("Total found: " + ratedBooks.size());
        }
    }

    // Print titles and prices for a given author
    public void printBookPricesByAuthor(String author) {
        Map<String, Double> prices = getBooksAndPricesByAuthor(author);
        if (prices.isEmpty()) {
            System.out.println("No price data for author: " + author);
        } else {
            System.out.println("\n--- Prices of books by " + author + " ---");
            double total = 0.0;
            int idx = 1;
            for (Map.Entry<String, Double> entry : prices.entrySet()) {
                System.out.println(idx++ + ". " + entry.getKey() + " - $" + entry.getValue());
                total += entry.getValue();
            }
            System.out.println("Books counted: " + prices.size());
            System.out.println("Combined price: $" + total);
            System.out.println("Average price: $" + String.format("%.2f", total / prices.size()));
        }
    }
}
