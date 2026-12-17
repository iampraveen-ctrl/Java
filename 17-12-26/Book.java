class Book {

    int isbn;
    String title;
    String author;

    static int count = 0;

    static {

        System.out.println("Library System Ready");
    }

    Book(int isbn, String title, String author) {

        this.isbn = isbn;
        this.title = title;
        this.author = author;

        count++;
    }

    void display() {

        System.out.println(isbn + " " + title + " " + author);
    }

    static void displayCount() {

        System.out.println("Total Books: " + count);
    }

    public static void main(String[] args) {

        Book b1 = new Book(101, "Java", "James");
        Book b2 = new Book(102, "Python", "Guido");
        Book b3 = new Book(103, "C", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        Book.displayCount();
    }
}