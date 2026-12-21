abstract class Payment {

    final int id;
    double amount;

    Payment(int id, double amount) {
        this.id = id;
        this.amount = amount;
    }

    void validate() {
        System.out.println("Transaction Validated");
    }

    abstract void process();

}

class CreditCard extends Payment {

    CreditCard(int id, double amount) {
        super(id, amount);
    }

    void process() {
        System.out.println("Credit Card Payment: " + amount);
    }
}

class UPI extends Payment {

    UPI(int id, double amount) {
        super(id, amount);
    }

    void process() {
        System.out.println("UPI Payment: " + amount);
    }
}

class NetBanking extends Payment {

    NetBanking(int id, double amount) {
        super(id, amount);
    }

    void process() {
        System.out.println("Net Banking Payment: " + amount);
    }
}

public class Ecommerce{

    public static void main(String[] args) {

        Payment p;

        p = new CreditCard(101, 5000);
        p.validate();
        p.process();

        System.out.println();

        p = new UPI(102, 2000);
        p.validate();
        p.process();

        System.out.println();

        p = new NetBanking(103, 3000);
        p.validate();
        p.process();
    }
}