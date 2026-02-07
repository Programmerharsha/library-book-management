package library;

import java.util.ArrayList;
import java.util.List;

public class library {
    private List<book> books;

    public library() {
        this.books = new ArrayList<>();
    }

    public void addBook(int id, String title, String author) {
        for (book b : books) {
            if (b.getId() == id) {
                System.out.println("Error: Book ID already exists.");
                return;
            }
        }
        books.add(new book(id, title, author));
        System.out.println("Book added successfully.");
    }


    public void removeBook(int id) {
        book book = findBookById(id);
        if (book != null) {
            books.remove(book);
            System.out.println("Book removed successfully.");
        } else {
            System.out.println("Error: Book not found.");
        }
    }


    public void issueBook(int id) {
        book book = findBookById(id);
        if (book != null) {
            if (book.isAvailable()) {
                book.setAvailable(false);
                System.out.println("Book issued successfully.");
            } else {
                System.out.println("Error: Book is already issued.");
            }
        } else {
            System.out.println("Error: Book not found.");
        }
    }


    public void returnBook(int id) {
        book book = findBookById(id);
        if (book != null) {
            if (!book.isAvailable()) {
                book.setAvailable(true);
                System.out.println("Book returned successfully");
            } else {
                System.out.println("Error: This book was not issued");
            }
        } else {
            System.out.println("Error: Book not found.");
        }
    }


    public void searchBook(String title) {
        boolean found = false;
        for (book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }


    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            for (book b : books) System.out.println(b);
        }
    }


    public void checkAvailability(int id) {
        book book = findBookById(id);
        if (book != null) {
            System.out.println("Book is " + (book.isAvailable() ? "Available" : "Issued"));
        } else {
            System.out.println("Error: Book not found.");
        }
    }

    private book findBookById(int id) {
        for (book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }
}

