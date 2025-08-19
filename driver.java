import java.util.*;

public class driver {
    public static void main(String[] args) {
        List<Book> books = DatasetReader.readBooks("data.csv");
        
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n* Amazon Bestsellers Queries *");
            System.out.println("1. Total number of books by an author");
            System.out.println("2. Show all authors");
            System.out.println("3. Show all books by an author");
            System.out.println("4. Show all books with a given rating");
            System.out.println("5. Show price of all books by an author");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter author name: ");
                    String author1 = sc.nextLine();
                    System.out.println("Total books: " + countBooksByAuthor(books, author1));
                    break;

                case 2:
                    System.out.println("All authors:");
                    printAllAuthors(books);
                    break;

                case 3:
                    System.out.print("Enter author name: ");
                    String author2 = sc.nextLine();
                    System.out.println("Books by " + author2 + ":");
                    printBooksByAuthor(books, author2);
                    break;

                case 4:
                    System.out.print("Enter rating: ");
                    double rating = sc.nextDouble();
                    System.out.println("Books with rating " + rating + ":");
                    printBooksByRating(books, rating);
                    break;

                case 5:
                    System.out.print("Enter author name: ");
                    String author3 = sc.nextLine();
                    System.out.println("Books and prices by " + author3 + ":");
                    printBooksAndPricesByAuthor(books, author3);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }

    // --- Query methods (same as before) ---
    public static int countBooksByAuthor(List<Book> books, String author) {
        int count = 0;
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                count++;
            }
        }
        return count;
    }

    public static void printAllAuthors(List<Book> books) {
        Set<String> authors = new HashSet<>();
        for (Book b : books) {
            authors.add(b.getAuthor());
        }
        for (String a : authors) {
            System.out.println(a);
        }
    }

    public static void printBooksByAuthor(List<Book> books, String author) {
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(b.getTitle());
            }
        }
    }

    public static void printBooksByRating(List<Book> books, double rating) {
        for (Book b : books) {
            if (b.getUserRating() == rating) {
                System.out.println(b.getTitle() + " by " + b.getAuthor());
            }
        }
    }

    public static void printBooksAndPricesByAuthor(List<Book> books, String author) {
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(b.getTitle() + " - $" + b.getPrice());
            }
        }
    }
}
