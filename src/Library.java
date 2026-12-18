
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>();

    private static final String FILE_NAME = "library.dat";

    // Constructor: Load saved data when Library starts
    public Library() {
        loadData();
    }

    // Save books and students into a file
    private void saveData() {

        try (ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(books);
            out.writeObject(students);

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load previously saved data
    @SuppressWarnings("unchecked")
    private void loadData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream in =
                new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            books = (ArrayList<Book>) in.readObject();
            students = (ArrayList<Student>) in.readObject();

            System.out.println("Previous library data loaded successfully!");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    // ==========================================
    // METHODS FOR JAVA SWING GUI
    // ==========================================

    // Add a book through the GUI
    public boolean addBook(int id, String title, String author) {

        for (Book book : books) {
            if (book.getBookId() == id) {
                return false;
            }
        }

        Book book = new Book(id, title, author);
        books.add(book);

        saveData();

        return true;
    }

    // Get all books for displaying in the GUI
    public ArrayList<Book> getBooks() {
        return books;
    }

    // Search a book by ID or title
    public Book searchBook(String searchText) {

        for (Book book : books) {

            if (String.valueOf(book.getBookId()).equals(searchText)
                    || book.getTitle().equalsIgnoreCase(searchText)) {

                return book;
            }
        }

        return null;
    }

    // Issue a book through the GUI
    public String issueBook(int id, String studentId, String name) {

        Book selectedBook = findBook(id);

        if (selectedBook == null) {
            return "Book not found!";
        }

        if (selectedBook.isIssued()) {
            return "This book is already issued!";
        }

        Student student = new Student(studentId, name);
        students.add(student);

        selectedBook.issueBook(student);

        saveData();

        return "Book issued successfully!";
    }

    // Return a book through the GUI
    public String returnBook(int id) {

        Book selectedBook = findBook(id);

        if (selectedBook == null) {
            return "Book not found!";
        }

        if (!selectedBook.isIssued()) {
            return "This book has not been issued.";
        }

        selectedBook.returnBook();

        saveData();

        return "Book returned successfully!";
    }

    // Find a book using its ID
    private Book findBook(int id) {

        for (Book book : books) {

            if (book.getBookId() == id) {
                return book;
            }
        }

        return null;
    }

    // ==========================================
    // ORIGINAL CONSOLE METHODS
    // ==========================================

    // 1. Add a new book
    public void addBook(Scanner sc) {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        if (addBook(id, title, author)) {
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Book ID already exists!");
        }
    }

    // 2. View all books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        System.out.println("\n------ BOOK DETAILS ------");

        for (Book book : books) {
            displayBook(book);
            System.out.println("--------------------------");
        }
    }

    // 3. Search books by ID or title
    public void searchBook(Scanner sc) {

        System.out.println("1. Search by Book ID");
        System.out.println("2. Search by Book Title");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        Book result = null;

        if (choice == 1) {

            System.out.print("Enter Book ID: ");
            String id = sc.nextLine();

            result = searchBook(id);

        } else if (choice == 2) {

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();

            result = searchBook(title);

        } else {
            System.out.println("Invalid choice!");
            return;
        }

        if (result == null) {
            System.out.println("Book not found!");
        } else {
            displayBook(result);
        }
    }

    // 4. Issue a book
    public void issueBook(Scanner sc) {

        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.println(issueBook(id, studentId, name));
    }

    // 5. Return a book
    public void returnBook(Scanner sc) {

        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();

        System.out.println(returnBook(id));
    }

    // Display book details
    private void displayBook(Book book) {

        System.out.println("\nBook ID: " + book.getBookId());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Status: "
                + (book.isIssued() ? "Issued" : "Available"));
    }
}
