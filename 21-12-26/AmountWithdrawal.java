abstract class BankAccount {

    final int accNo;
    double balance;
    final int minBalance = 5000;

    BankAccount(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
    }

    abstract void withdraw(double amount);

    void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Minimum Balance Required");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class AmountWithdrawal{

    public static void main(String[] args) {

        BankAccount b;

        b = new SavingsAccount(101, 20000);
        b.deposit(5000);
        b.withdraw(10000);
        b.display();

        System.out.println();

        b = new CurrentAccount(102, 30000);
        b.deposit(5000);
        b.withdraw(10000);
        b.display();
    }
}