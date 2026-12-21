

class BankAccount {
    protected int accountNumber;
    protected double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount)
            throws java.io.IOException {
        if (amount <= balance) {
            balance -= amount;
            return balance;
        }
        throw new java.io.IOException("Insufficient balance");
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {
        if (balance - amount >= 5000) {
            balance -= amount;
            return balance;
        }
        throw new java.io.IOException("Minimum balance Rs.5000 required");
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= -50000) {
            balance -= amount;
            return balance;
        }
        throw new IllegalArgumentException("Overdraft limit exceeded");
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance -= amount;
            return balance;
        }
        throw new IllegalArgumentException("Withdrawal limit exceeded");
    }
}

public class BankAccountDemo {

    public static void main(String[] args) {

        BankAccount account;

        try {
            account = new SavingsAccount(101, 20000);
            System.out.println("Savings Balance: " +
                    account.withdraw(5000));

            account = new CurrentAccount(102, 10000);
            System.out.println("Current Balance: " +
                    account.withdraw(30000));

            account = new SeniorCitizenAccount(103, 10000);
            System.out.println("Senior Citizen Balance: " +
                    account.withdraw(11000));

        } catch (Exception e) {
            System.out.println("Withdrawal rejected: " + e.getMessage());
        }
    }
}
