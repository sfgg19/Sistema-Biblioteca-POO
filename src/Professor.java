import java.util.ArrayList;
import java.util.List;

public class Professor extends User {
    private List<Book> borrowedBooks;

    public Professor(String ci, String name, String email, String password) {
        super(ci, name, email, password);
        this.borrowedBooks = new ArrayList<>();
    }

    @Override
    public String generateUserID() {
        return "DOC-" + getCi();
    }

    public void bookRegister(Book book) {
        borrowedBooks.add(book); // [cite: 48]
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
}
