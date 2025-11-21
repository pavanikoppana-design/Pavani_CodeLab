
class Book {
    String title;
    String author;
    double price;
}

public class Main1 {
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.title = "Java Basics";
        b1.author = "James Gosling";
        b1.price = 499.99;

        Book b2 = new Book();
        b2.title = "Effective Java";
        b2.author = "Joshua Bloch";
        b2.price = 799.50;

        System.out.println(b1.title + " by " + b1.author + " - ₹" + b1.price);
        System.out.println(b2.title + " by " + b2.author + " - ₹" + b2.price);
    }
}
