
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

    // Parameterised constructor
    Book(String t) {
        title = t;
        author = "Unknown";
        price = 0.0;
    }

    // Overloaded constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 0.0;
    }

    // Another overloaded constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs." + price);
        System.out.println("----------------------");
    }
}

// Driver class
public class BookDemo {
    public static void main(String[] args) {

        Book b1 = new Book();
        Book b2 = new Book("Java Programming");
        Book b3 = new Book("Python Basics", "John Smith");
        Book b4 = new Book("Data Structures", "Mark Allen", 450.0);

        System.out.println("DEFAULT CONSTRUCTOR:");
        b1.display();

        System.out.println("ONE PARAMETER CONSTRUCTOR:");
        b2.display();

        System.out.println("TWO PARAMETER CONSTRUCTOR:");
        b3.display();

        System.out.println("THREE PARAMETER CONSTRUCTOR:");
        b4.display();
    }
}
