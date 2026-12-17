
class Consumer {
    int consumerNumber;
    double unitsConsumed;

    static double pricePerUnit = 5.50;

    Consumer(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Price Per Unit: Rs." + pricePerUnit);
        calculateBill(unitsConsumed);
        System.out.println();
    }

    static void calculateBill(double units) {
        double billAmount = units * pricePerUnit;
        System.out.println("Bill Amount: Rs." + billAmount);
    }

    static void changeRate(double newRate) {
        pricePerUnit = newRate;
        System.out.println("Electricity Rate Updated to Rs." + pricePerUnit);
        System.out.println();
    }
}

public class ElectricityBillingSystem {
    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 300);

        System.out.println("Initial Electricity Rate: Rs.5.50");
        System.out.println();

        c1.display();
        c2.display();
        c3.display();

        // Calculate bill without creating an object
        System.out.println("Bill for 150 Units:");
        Consumer.calculateBill(150);

        System.out.println();

        // Change common electricity rate
        Consumer.changeRate(7.00);

        System.out.println("After Rate Revision:");
        c1.display();
        c2.display();
        c3.display();

        System.out.println("Bill for 150 Units:");
        Consumer.calculateBill(150);
    }
}
