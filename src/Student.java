import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private List<Book> borrowedBooks;

    public Student(String ci, String name, String email, String password) {
        super(ci, name, email, password);
        this.borrowedBooks = new ArrayList<>();
    }

    @Override
    public String generateUserID() {
        return "EST-" + getCi();
    }

    public void bookRegister(Book book) {
        borrowedBooks.add(book);
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
}
