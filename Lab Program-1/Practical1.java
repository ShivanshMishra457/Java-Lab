class Book {
    private String title;
    private String author;
    private double price;
    private int pages;

    // 1. Default constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
        pages = 0;
        System.out.println("Default constructor called");
    }

    // 2. Parameterised constructor (all fields)
    Book(String title, String author, double price, int pages) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.pages = pages;
        System.out.println("4-parameter constructor called");
    }

    // 3. Overloaded constructor (title and author only)
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 0.0;
        this.pages = 0;
        System.out.println("2-parameter constructor called");
    }

    // 4. Overloaded constructor (title, author, price)
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.pages = 0;
        System.out.println("3-parameter constructor called");
    }

    void display() {
        System.out.println("Title: " + title + ", Author: " + author
                + ", Price: Rs." + price + ", Pages: " + pages);
        System.out.println();
    }
}

// Driver class
public class Practical1 {
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.display();

        Book b2 = new Book("Java Basics", "James", 499.0, 350);
        b2.display();

        Book b3 = new Book("Python Guide", "Guido");
        b3.display();

        Book b4 = new Book("C Programming", "Dennis", 299.0);
        b4.display();
    }
}
