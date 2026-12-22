
class Payment {
    final String transactionId;
    double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction validation successful");
        } else {
            System.out.println("Invalid payment amount");
        }
    }

    void processPayment() {
        System.out.println("Payment processing method");
    }

    void displayDetails() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: Rs. " + amount);
    }
}

class CreditCard extends Payment {

    CreditCard(String transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        if (amount > 0) {
            System.out.println("Credit Card payment processed successfully");
        } else {
            System.out.println("Payment failed");
        }
    }
}

class UPI extends Payment {

    UPI(String transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        if (amount > 0) {
            System.out.println("UPI payment processed successfully");
        } else {
            System.out.println("Payment failed");
        }
    }
}

class NetBanking extends Payment {

    NetBanking(String transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        if (amount > 0) {
            System.out.println("Net Banking payment processed successfully");
        } else {
            System.out.println("Payment failed");
        }
    }
}

public class ECommercePaymentGateway {
    public static void main(String[] args) {

        CreditCard card = new CreditCard("TXN101", 5000);
        UPI upi = new UPI("TXN102", 2000);
        NetBanking bank = new NetBanking("TXN103", 3000);

        System.out.println("CREDIT CARD PAYMENT");
        card.displayDetails();
        card.validateTransaction();
        card.processPayment();

        System.out.println();

        System.out.println("UPI PAYMENT");
        upi.displayDetails();
        upi.validateTransaction();
        upi.processPayment();

        System.out.println();

        System.out.println("NET BANKING PAYMENT");
        bank.displayDetails();
        bank.validateTransaction();
        bank.processPayment();
    }
}
