
class Customer {
    int customerId;
    String customerName;
    int cartProducts;

    static int totalProducts = 0;

    Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.cartProducts = 0;
    }

    void addProducts(int count) {
        cartProducts += count;
        totalProducts += count;
    }

    void display() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartProducts);
        System.out.println();
    }

    static void displayTotalProducts() {
        System.out.println("Total Products in All Carts: " + totalProducts);
    }
}

public class OnlineShoppingCartSystem {
    public static void main(String[] args) {

        Customer c1 = new Customer(101, "Arun");
        Customer c2 = new Customer(102, "Priya");
        Customer c3 = new Customer(103, "Kavin");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotalProducts();
    }
}
