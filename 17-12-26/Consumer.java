class Consumer {

    int number;
    double units;

    static double rate = 5.50;

    Consumer(int number, double units) {
        this.number = number;
        this.units = units;
    }

    void display() {

        System.out.println(number + " " + units);
    }

    static void calculateBill(double units) {

        double bill = units * rate;

        System.out.println("Bill: " + bill);
    }

    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        c1.display();
        c2.display();

        Consumer.calculateBill(c1.units);
        Consumer.calculateBill(c2.units);

        rate = 6.50;

        System.out.println("Updated Rate: " + rate);

        Consumer.calculateBill(c1.units);
        Consumer.calculateBill(c2.units);
    }
}