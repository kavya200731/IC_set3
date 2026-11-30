
abstract class Product {
    int productId;
    String productName;
    double price;

    // Constructor
    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Abstract Method
    abstract void calculateDiscount();
}

class Electronics extends Product {

    Electronics(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    // Method Overriding
    void calculateDiscount() {
        double discount = price * 10 / 100;
        double finalPrice = price - discount;

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Original Price: " + price);
        System.out.println("Discount Amount: " + discount);
        System.out.println("Final Price: " + finalPrice);
    }
}

public class ElectronicsMain {
    public static void main(String[] args) {

        Electronics e = new Electronics(201, "Mobile", 20000);

        e.calculateDiscount();
    }
}
