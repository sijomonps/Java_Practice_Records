// Date: 27-08-2026

class LibraryItem {
    public String title;
    protected String author;
    private double price;

    // Constructor
    LibraryItem(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Getter method for price
    public double getPrice() {
        return price;
    }
}

class Book extends LibraryItem {
    String publisher;
    int edition;

    // Constructor
    Book(String title, String author, double price, String publisher, int edition) {
        super(title, author, price);
        this.publisher = publisher;
        this.edition = edition;
    }

    // Display book details
    void displayBookDetails() {
        System.out.println("Book Details");
        System.out.println("------------");
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Publisher : " + publisher);
        System.out.println("Edition : " + edition);
        System.out.println("Price : " + getPrice());
    }
}

public class Task5_LibraryItemAndBook {
    public static void main(String[] args) {
        // Create book object
        Book book = new Book("Java Programming", "Herbert Schildt", 650.0, "McGraw Hill", 12);

        // Display details
        book.displayBookDetails();
    }
}