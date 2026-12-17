class Customer {

    String name;
    int products = 0;

    static int total = 0;

    Customer(String name) {
        this.name = name;
    }

    void addProduct(int n) {

        products = products + n;
        total = total + n;
    }

    void display() {

        System.out.println(name + " Cart: " + products);
    }

    static void displayTotal() {
        System.out.println("Total Products: " + total);
    }

    public static void main(String[] args) {

        Customer c1 = new Customer("Praveen");
        Customer c2 = new Customer("Arun");
        Customer c3 = new Customer("Kumar");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotal();
    }
}