
class BankAccount {
    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println();
    }

    static void calculateInterest(BankAccount account) {
        double interest = account.balance * interestRate / 100;
        System.out.println("Interest for Account "
                + account.accountNumber + ": " + interest);
    }

    static void changeInterestRate(double rate) {
        interestRate = rate;
        System.out.println("Interest Rate Updated to " + interestRate + "%");
        System.out.println();
    }
}

public class BankAccountManagement {
    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);
        BankAccount a3 = new BankAccount(103, 30000);

        System.out.println("Initial Interest Rate: 6%");
        a1.display();
        a2.display();
        a3.display();

        BankAccount.calculateInterest(a1);
        BankAccount.calculateInterest(a2);
        BankAccount.calculateInterest(a3);

        System.out.println();

        BankAccount.changeInterestRate(8.0);

        System.out.println("After Changing Interest Rate:");

        a1.display();
        a2.display();
        a3.display();


        BankAccount.calculateInterest(a1);
        BankAccount.calculateInterest(a2);
        BankAccount.calculateInterest(a3);
    }
}
