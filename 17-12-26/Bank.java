class Bank {

    int accNo;
    double balance;

    static double rate = 6.0;

    Bank(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    void display() {
        System.out.println(accNo + " " + balance);
    }

    static void calculateInterest(double balance) {
        double interest = balance * rate / 100;
        System.out.println("Interest: " + interest);
    }

    public static void main(String[] args) {

        Bank b1 = new Bank(101, 10000);
        Bank b2 = new Bank(102, 20000);

        b1.display();
        b2.display();

        Bank.calculateInterest(b1.balance);
        Bank.calculateInterest(b2.balance);

        rate = 8.0;

        System.out.println("Updated Rate: " + rate);

        Bank.calculateInterest(b1.balance);
        Bank.calculateInterest(b2.balance);
    }
}