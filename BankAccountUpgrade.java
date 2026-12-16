
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    // Constructor
    BankAccount(int a, String n, double b) {
        accountNumber = a;
        holderName = n;
        balance = b;
    }

    // Display method
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    // Copy constructor
    SavingsAccount(BankAccount obj, double rate, double min) {
        super(obj.accountNumber, obj.holderName, obj.balance);
        interestRate = rate;
        minimumBalance = min;
    }

    // Withdraw method (Overriding)
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    // Credit interest
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest Added: " + interest);
    }
}

public class BankAccountUpgrade {
    public static void main(String[] args) {

        // Existing bank account
        BankAccount b1 = new BankAccount(101, "Arun", 10000);

        // Savings account created as a copy
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("Account Details:");
        s1.display();

        System.out.println("\nFirst Withdrawal:");
        s1.withdraw(3000);

        System.out.println("\nSecond Withdrawal:");
        s1.withdraw(6000);

        System.out.println("\nAfter Interest:");
        s1.creditInterest();

        System.out.println("\nFinal Account Details:");
        s1.display();
    }
}
