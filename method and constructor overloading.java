
class FundTransfer {

    double balance;
    String customerName;

    // 1. Default Constructor
    FundTransfer() {
        balance = 100000;
        customerName = "Default Customer";
    }

    // 2. Parameterized Constructor
    FundTransfer(double amount) {
        balance = amount;
        customerName = "New Customer";
    }

    // 3. Constructor Overloading
    FundTransfer(double amount, String name) {
        balance = amount;
        customerName = name;
    }

    // 1. NEFT Transfer
    void transfer(long accountNo, double amount) {

        System.out.println("\nNEFT Transfer");

        if (amount <= balance) {
            balance = balance - amount;

            System.out.println("Account Number: " + accountNo);
            System.out.println("Amount: " + amount);
            System.out.println("Transaction Fee: 0");
            System.out.println("Remaining Balance: " + balance);
            System.out.println("Transfer Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Transfer
    void transfer(String upiId, double amount) {

        System.out.println("\nUPI Transfer");

        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected");

        } else if (amount <= balance) {
            balance = balance - amount;

            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: " + amount);
            System.out.println("Remaining Balance: " + balance);
            System.out.println("Transfer Successful");

        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 3. IMPS / NEFT Transfer
    void transfer(long accountNo, double amount, boolean isImmediate) {

        System.out.println("\nIMPS / NEFT Transfer");

        if (isImmediate) {

            double fee = 5;
            double gst = fee * 18 / 100;
            double totalFee = fee + gst;
            double total = amount + totalFee;

            if (total <= balance) {
                balance = balance - total;

                System.out.println("Account Number: " + accountNo);
                System.out.println("Mode: IMPS");
                System.out.println("Amount: " + amount);
                System.out.println("Transaction Fee: " + fee);
                System.out.println("GST: " + gst);
                System.out.println("Total Fee: " + totalFee);
                System.out.println("Remaining Balance: " + balance);
                System.out.println("Transfer Successful");

            } else {
                System.out.println("Insufficient Balance");
            }

        } else {

            if (amount <= balance) {
                balance = balance - amount;

                System.out.println("Mode: NEFT");
                System.out.println("Transaction Fee: 0");
                System.out.println("Remaining Balance: " + balance);

            } else {
                System.out.println("Insufficient Balance");
            }
        }
    }

    // 4. Mobile Wallet Transfer
    void transfer(String mobileNo, int amount) {

        System.out.println("\nMobile Wallet Transfer");

        if (amount <= balance) {
            balance = balance - amount;

            System.out.println("Mobile Number: " + mobileNo);
            System.out.println("Amount: " + amount);
            System.out.println("Remaining Balance: " + balance);
            System.out.println("Transfer Successful");

        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // Main Method
    public static void main(String[] args) {

        // Calling Default Constructor
        FundTransfer obj1 = new FundTransfer();

        System.out.println("Customer: " + obj1.customerName);
        obj1.transfer(123456789L, 5000.0);

        // Calling Parameterized Constructor
        FundTransfer obj2 = new FundTransfer(50000);

        System.out.println("\nCustomer: " + obj2.customerName);
        obj2.transfer("hari@upi", 2000.0);

        // Calling Two Parameter Constructor
        FundTransfer obj3 = new FundTransfer(100000, "Harish");

        System.out.println("\nCustomer: " + obj3.customerName);
        obj3.transfer(987654321L, 10000.0, true);

        FundTransfer obj4 = new FundTransfer(20000, "Wallet User");
        obj4.transfer("9876543210", 500);
    }
}

