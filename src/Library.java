import java.util.ArrayList;
import java.util.List;

public class Library {
    private String libraryID;
    private String name;
    private List<User> users;
    private List<Book> books;

    public Library(String libraryID, String name) {
        this.libraryID = libraryID;
        this.name = name;
        this.users = new ArrayList<>();
        this.books = new ArrayList<>();
    }

    public void registerUser(User user) { users.add(user); }
    public void registerBook(Book book) { books.add(book); }

    public void loanBook(User user, Book book) {
        if (!users.contains(user)) {
            System.out.println("Error: El usuario no pertenece a la biblioteca.");
            return;
        }
        if (!books.contains(book)) {
            System.out.println("Error: El libro no existe en el catálogo.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("El libro no está disponible"); // [cite: 111]
            return;
        }

        book.setAvailable(false);

        if (user instanceof Student) {
            ((Student) user).bookRegister(book);
            System.out.println("El libro fue prestado exitosamente al estudiante " + user.getName());
        } else if (user instanceof Professor) {
            ((Professor) user).bookRegister(book);
            System.out.println("El libro fue prestado exitosamente al docente " + user.getName());
        }
    }

    public List<User> getUsers() { return users; }
}