class BankAccount {
    double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    public double withdraw(double amount) {
        return balance - amount;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            return balance - amount;
        }
        System.out.println("Minimum balance required");
        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(double balance) {
        super(balance);
    }

    public double withdraw(double amount) {
        if (amount <= balance + 50000) {
            return balance - amount;
        }
        System.out.println("Overdraft limit exceeded");
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(double balance) {
        super(balance);
    }

    public double withdraw(double amount) {
        return balance - amount + 2000;
    }
}

public class Bank{
    public static void main(String[] args) {

        BankAccount b;

        b = new SavingsAccount(20000);
        System.out.println("Savings Balance: " + b.withdraw(5000));

        b = new CurrentAccount(10000);
        System.out.println("Current Balance: " + b.withdraw(30000));

        b = new SeniorCitizenAccount(20000);
        System.out.println("Senior Balance: " + b.withdraw(5000));
    }
}