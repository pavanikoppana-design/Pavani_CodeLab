class Book {
    String title;
    String author;
    double price;

    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println(title + " by " + author + " - ₹" + price);
    }
}

public class Main3 {
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "James Gosling", 500);
        b1.display();
    }
}
