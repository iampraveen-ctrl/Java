import java.util.ArrayList;

class LibraryItem {

    int id;
    String title;
    int year;

    static int count = 0;

    LibraryItem() {
        count++;
    }

    LibraryItem(int id, String title, int year) {
        this();
        this.id = id;
        this.title = title;
        this.year = year;
    }

    LibraryItem(LibraryItem l) {
        this(l.id, l.title, l.year);
    }

    void display() {
        System.out.println(id + " " + title + " " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {

    String author;
    int pages;

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book() {
        super();
    }

    Book(Book b) {
        this(b.id, b.title, b.year, b.author, b.pages);
    }

    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {

    int edition;
    boolean restricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        this.restricted = restricted;
    }

    double lateFee(int days) {
        return restricted ? 0 : days * 2;
    }
}

class Magazine extends LibraryItem {

    int issue;
    String publisher;

    Magazine(int id, String title, int year,
             int issue, String publisher) {

        super(id, title, year);
        this.issue = issue;
        this.publisher = publisher;
    }

    double lateFee(int days) {
        return days;
    }
}

class Library {

    public static void main(String[] args) {

        ArrayList<LibraryItem> list = new ArrayList<>();

        list.add(new Book(1, "Java", 2026, "Arun", 300));

        list.add(new ReferenceBook(
            2, "Python", 2025, "Bala", 400, 2, true
        ));

        list.add(new Magazine(
            3, "Tech", 2026, 10, "ABC"
        ));

        for (LibraryItem x : list) {

            x.display();

            System.out.println("Late Fee: " + x.lateFee(5));
        }

        System.out.println("Total Items: " + LibraryItem.count);
    }
}