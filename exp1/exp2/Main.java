class Book {
    String title;
    String author;
    double price;

    // Default constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 0.0;
    }

    // Overloaded constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("----------------");
    }
}

public class Main {
    public static void main(String[] args) {

        // Creating three objects
        Book b1 = new Book();

        Book b2 = new Book("Java", "James Gosling");

        Book b3 = new Book("Python", "Guido", 500.0);

        // Display object details
        b1.display();
        b2.display();
        b3.display();
    }
}
