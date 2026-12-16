class BankAccount {

    int accNo;
    String name;
    double balance;

    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {

    double rate;
    double minBalance;

    SavingsAccount(BankAccount b, double rate, double minBalance) {
        super(b.accNo, b.name, b.balance);
        this.rate = rate;
        this.minBalance = minBalance;
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
            System.out.println("Withdrawal successful: " + amount);
        } else {
            System.out.println("Withdrawal rejected");
        }
    }

    void interest() {
        balance += balance * rate / 100;
    }

    void display() {
        System.out.println(accNo + " " + name + " " + balance);
    }

    public static void main(String[] args) {

        BankAccount b = new BankAccount(101, "Praveen", 10000);

        SavingsAccount s = new SavingsAccount(b, 5, 2000);

        s.withdraw(3000);
        s.withdraw(6000);

        s.interest();
        s.display();
    }
}