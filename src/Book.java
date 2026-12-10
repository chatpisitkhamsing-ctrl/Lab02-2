//680610743 Chatpisit Khamsing
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknown title","Unknown author",0.0);
    }
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public String getDetails() {
        return "Title: " + this.title + "\n" +
                "Author: " + this.author + "\n" +
                "Price:" + this.price;
    }
    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }
    public void applyDiscount(double discountPercent) {
        if (discountPercent <= 0.0 || discountPercent >= 100.0) {
            System.out.println("Invalid discount percentage: " + discountPercent);
            return;
        }

        this.price = this.price * (1.0 - (discountPercent / 100.0));
        System.out.println("Applied " + discountPercent + "% discount. New price: " + this.price);
    }
}
