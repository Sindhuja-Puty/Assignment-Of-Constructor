class Book {
    String title;
    double price;
    Book(String t, double p) {
        title = t;
        price = p;
    }
    Book(Book b) {
        title = b.title;
        price = b.price;
    }
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
    }
}
public class Book1 {
    public static void main(String[] args) {
        Book b1 = new Book("Core Java", 750);
        Book b2 = new Book(b1);
        System.out.println("Original Book:");
        b1.display();
        System.out.println("\nCopied Book:");
        b2.display();
    }
}
