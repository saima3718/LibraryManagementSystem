import java.util.ArrayList;
import java.util.List;

class Book {
    private String title;
    private String author;
    private String dueDate;
    private boolean isIssued;

    Book(String title, String author, String dueDate) {
        this.title = title;
        this.author = author;
        this.dueDate = dueDate;
        this.isIssued = false;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getDueDate() { return dueDate; }
    public boolean isIssued() { return isIssued; }

    public void setIssued(boolean issued) { this.isIssued = issued; }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + 
               ", Due date: " + dueDate + ", Issued: " + isIssued;
    }
}


class User {
    private String userId;
    private String name;
    private List<Book> issuedBooks;

    User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public List<Book> getIssuedBooks() { return issuedBooks; }

    public void issueBook(Book book) {
        if (!book.isIssued()) {
            issuedBooks.add(book);
            book.setIssued(true);
            System.out.println(book.getTitle() + " issued to " + name);
        } else {
            System.out.println(book.getTitle() + " is already issued.");
        }
    }

    public void returnBook(Book book) {
        if (issuedBooks.remove(book)) {
            book.setIssued(false);
            System.out.println(book.getTitle() + " returned by " + name);
        } else {
            System.out.println(book.getTitle() + " was not issued to " + name);
        }
    }

    @Override
    public String toString() {
        return "User ID: " + userId + ", Name: " + name;
    }
}

class Library {
    private List<Book> books;
    private List<User> users;

    Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.getTitle() + " added to the library.");
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println(user.getName() + " added as a user.");
    }

    public Book findBookBydueDate(String dueDate) {
        for (Book book : books) {
            if (book.getDueDate().equals(dueDate)) {
                return book;
            }
        }
        return null;
    }

    public User findUserById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    public void issueBook(String userId, String dueDate) {
        User user = findUserById(userId);
        Book book = findBookBydueDate(dueDate);

        if (user != null && book != null) {
            user.issueBook(book);
        } else {
            System.out.println("Invalid User ID or Book dueDate.");
        }
    }

    public void returnBook(String userId, String dueDate) {
        User user = findUserById(userId);
        Book book = findBookBydueDate(dueDate);

        if (user != null && book != null) {
            user.returnBook(book);
        } else {
            System.out.println("Invalid User ID or Book dueDate.");
        }
    }

    public void displayAllBooks() {
        System.out.println("\n--- All Books in Library ---");
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    public void displayAllUsers() {
        System.out.println("\n--- All Users ---");
        if (users.isEmpty()) {
            System.out.println("No users registered.");
        } else {
            for (User user : users) {
                System.out.println(user);
                if (!user.getIssuedBooks().isEmpty()) {
                    System.out.println("  Issued Books:");
                    for (Book issuedBook : user.getIssuedBooks()) {
                        System.out.println("    - " + issuedBook.getTitle());
                    }
                }
            }
        }
    }
}
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library myLibrary = new Library();

        // Add books
        Book book1 = new Book("The Lord of the Rings", "J.R.R. Tolkien", "15 day");
        Book book2 = new Book("Pride and Prejudice", "Jane Austen", "16 day");
        myLibrary.addBook(book1);
        myLibrary.addBook(book2);

        // Add users
        User user1 = new User("U001", "Saima khatoon");
        User user2 = new User("U002", "Sarah chaudhary");
        myLibrary.addUser(user1);
        myLibrary.addUser(user2);

        // Display initial state
        myLibrary.displayAllBooks();
        myLibrary.displayAllUsers();

        // Issue books
        myLibrary.issueBook("U001", "15 day");
        myLibrary.issueBook("U002", "17 day");
        myLibrary.issueBook("U001", "15 day");

        // Display state after issuing
        myLibrary.displayAllBooks();
        myLibrary.displayAllUsers();

        // Return books
        myLibrary.returnBook("U001", "15 day");
        myLibrary.returnBook("U001", "16 day");

        // Display final state
        myLibrary.displayAllBooks();
        myLibrary.displayAllUsers();
    }
}