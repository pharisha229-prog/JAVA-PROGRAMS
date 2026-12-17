
class Book {
    String isbn;
    String title;
    String author;

    static int totalBooks = 0;

    // Static block
    static {
        System.out.println("Library Book Management System is Ready!");
        System.out.println();
    }

    // Constructor
    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    // Display book details
    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    // Display total books
    static void displayTotalBooks() {
        System.out.println("Total Books in Library: " + totalBooks);
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {

        Book b1 = new Book("ISBN101", "Java Programming", "James");
        Book b2 = new Book("ISBN102", "Python Basics", "Guido");
        Book b3 = new Book("ISBN103", "C Programming", "Dennis");
        Book b4 = new Book("ISBN104", "Web Development", "Jon");

        b1.display();
        b2.display();
        b3.display();
        b4.display();

        Book.displayTotalBooks();
    }
}
