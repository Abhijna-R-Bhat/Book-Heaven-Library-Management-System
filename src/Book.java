
import java.io.Serializable;

public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    private int bookId;
    private String title;
    private String author;
    private boolean issued;
    private Student issuedTo;

    // Constructor
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
        this.issuedTo = null;
    }

    // Getters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public Student getIssuedTo() {
        return issuedTo;
    }

    // Issue book
    public void issueBook(Student student) {
        issued = true;
        issuedTo = student;
    }

    // Return book
    public void returnBook() {
        issued = false;
        issuedTo = null;
    }
}
