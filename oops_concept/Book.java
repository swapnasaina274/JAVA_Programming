class Book {
    // Instance variables (unique to each book)
    private String title;
    private String author;

    // Static variable (shared across all instances of Book)
    private static int totalBooks = 0;

    // Constructor
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        totalBooks++; // Increment the static counter every time a new Book is created
    }

    // Instance method to display individual book details
    public void displayBookDetails() {
        System.out.println("Title: \"" + title + "\" | Author: " + author);
    }

    // Static method to display the total count of books
    public static void displayTotalBooks() {
        System.out.println("Total books in library: " + totalBooks);
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        // Check count before creating any books
        Book.displayTotalBooks();

        // Create Book objects
        Book b1 = new Book("Clean Code", "Robert C. Martin");
        Book b2 = new Book("Effective Java", "Joshua Bloch");
        Book b3 = new Book("Head First Design Patterns", "Eric Freeman");

        System.out.println("\n--- Book Details ---");
        b1.displayBookDetails();
        b2.displayBookDetails();
        b3.displayBookDetails();

        System.out.println();
        // Call the static method directly using the class name
        Book.displayTotalBooks();
    }
}
