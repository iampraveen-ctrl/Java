class Product {

    int id;
    String name;
    double price;

    static double tax;

    static {

        tax = 18.0;
        System.out.println("Inventory System Ready");
    }

    Product(int id, String name, double price) {

        this.id = id;
        this.name = name;
        this.price = price;
    }

    void display() {

        System.out.println(id + " " + name + " " + price);
    }

    static void calculatePrice(double price) {

        double total = price + (price * tax / 100);

        System.out.println("Final Price: " + total);
    }

    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);

        p1.display();
        p2.display();

        Product.calculatePrice(p1.price);
        Product.calculatePrice(p2.price);

        tax = 12.0;

        System.out.println("Updated Tax: " + tax);

        Product.calculatePrice(p1.price);
        Product.calculatePrice(p2.price);
    }
}