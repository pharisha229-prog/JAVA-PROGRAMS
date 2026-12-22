
class BankAccount {
    final int accountNumber;
    final double MIN_BALANCE = 5000;
    protected double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs. " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    void withdraw(double amount) {
        System.out.println("Withdrawal rule not defined");
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs. " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance of Rs. 5000 must be maintained");
        }
    }
}

class CurrentAccount extends BankAccount {

    double overdraftLimit = 10000;

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Current account withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }
}

public class SecureBankingSystem {
    public static void main(String[] args) {

        SavingsAccount savings = new SavingsAccount(1001, 20000);

        CurrentAccount current = new CurrentAccount(1002, 15000);

        System.out.println("SAVINGS ACCOUNT");
        savings.deposit(5000);
        savings.withdraw(3000);
        savings.displayBalance();

        System.out.println();

        System.out.println("CURRENT ACCOUNT");
        current.deposit(5000);
        current.withdraw(25000);
        current.displayBalance();
    }
}
