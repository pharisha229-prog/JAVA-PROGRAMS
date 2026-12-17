
class Product {
    int productId;
    String name;
    double price;

    static double taxPercentage;

    // Static block
    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Initialized");
        System.out.println("Initial Tax Percentage: " + taxPercentage + "%");
        System.out.println();
    }

    // Constructor
    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // Display product details
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: Rs." + price);

        calculateFinalPrice(price);
        System.out.println();
    }

    // Static method to calculate final price
    static void calculateFinalPrice(double price) {
        double tax = price * taxPercentage / 100;
        double finalPrice = price + tax;

        System.out.println("Final Price: Rs." + finalPrice);
    }

    // Change common tax percentage
    static void changeTax(double newTax) {
        taxPercentage = newTax;
        System.out.println("Tax Percentage Updated to " + taxPercentage + "%");
        System.out.println();
    }
}

public class ProductInventoryManagementSystem {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 5000);

        System.out.println("Products Before Tax Revision:");
        p1.display();
        p2.display();
        p3.display();

        // Calculate price without creating an object
        System.out.println("Final Price for Rs.10000:");
        Product.calculateFinalPrice(10000);

        System.out.println();

        // Change common tax percentage
        Product.changeTax(12.0);

        System.out.println("Products After Tax Revision:");
        p1.display();
        p2.display();
        p3.display();

        System.out.println("Final Price for Rs.10000:");
        Product.calculateFinalPrice(10000);
    }
}
