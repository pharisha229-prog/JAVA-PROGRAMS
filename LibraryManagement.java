import java.util.*;

class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;

    // Placeholder constructor
    LibraryItem() {
        id = 0;
        title = "Unknown";
        year = 0;
        count++;
    }

    // Parameterized constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {
        this.id = item.id;
        this.title = item.title;
        this.year = item.year;
        count++;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book(int id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year, String author,
                  int pages, int edition, boolean isRestricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
        System.out.println("Cannot be borrowed");
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    double lateFee(int days) {
        return days * 1;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        Book b1 = new Book(101, "Java Programming", 2024,
                           "James", 300);

        ReferenceBook r1 = new ReferenceBook(
            102, "Data Structures", 2023,
            "Mark", 400, 2, true
        );

        Magazine m1 = new Magazine(
            103, "Science Today", 2025, 10, "ABC Publications"
        );

        Book b2 = new Book();       // Placeholder
        Book b3 = new Book(b1);     // Copy

        items.add(b1);
        items.add(r1);
        items.add(m1);
        items.add(b2);
        items.add(b3);

        for (LibraryItem item : items) {
            System.out.println("\n-------------------");
            item.display();

            if (item instanceof ReferenceBook) {
                System.out.println("Late Fee: Not Borrowable");
            } else {
                System.out.println("Late Fee: Rs. " + item.lateFee(5));
            }
        }

        System.out.println("\nTotal Items Created: " + LibraryItem.count);
    }
}