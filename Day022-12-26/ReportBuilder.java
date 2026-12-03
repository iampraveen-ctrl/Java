class ReportBuilder {

    String title;
    String author;
    int pages;
    String format;
    boolean colour;

    ReportBuilder(String title) {
        this(title, "Unknown", 1, "PDF", false);
    }

    ReportBuilder(String title, String author) {
        this(title, author, 1, "PDF", false);
    }

    ReportBuilder(String title, String author, int pages) {
        this(title, author, pages, "PDF", false);
    }

    ReportBuilder(String title, String author, int pages,
                  String format, boolean colour) {

        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    private ReportBuilder(String title, String author,
                          int pages, String format,
                          boolean colour, boolean factory) {

        this(title, author, pages, format, colour);
    }

    static ReportBuilder quick(String title) {
        return new ReportBuilder(
            title, "Unknown", 1, "PDF", false, true
        );
    }

    static ReportBuilder full(String title, String author,
                              int pages) {

        return new ReportBuilder(
            title, author, pages, "PDF", false, true
        );
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Format: " + format);
        System.out.println("Colour: " + colour);
        System.out.println();
    }

    static class Builder {

        String title;
        String author = "Unknown";
        int pages = 1;
        String format = "PDF";
        boolean colour = false;

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(boolean colour) {
            this.colour = colour;
            return this;
        }

        ReportBuilder build() {
            return new ReportBuilder(
                title, author, pages, format, colour
            );
        }
    }

    public static void main(String[] args) {

        ReportBuilder r1 =
            new ReportBuilder("Java Report", "Praveen", 10);

        ReportBuilder r2 =
            ReportBuilder.quick("Java Report");

        ReportBuilder r3 =
            ReportBuilder.full("Java Report", "Praveen", 10);

        ReportBuilder r4 =
            new Builder("Java Report")
                .author("Praveen")
                .pages(10)
                .format("PDF")
                .colour(true)
                .build();

        System.out.println("Telescoping Constructor:");
        r1.display();

        System.out.println("Static Factory:");
        r2.display();

        System.out.println("Full Factory:");
        r3.display();

        System.out.println("Builder Pattern:");
        r4.display();
    }
}
