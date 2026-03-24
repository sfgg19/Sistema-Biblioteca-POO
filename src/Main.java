

public class Main {
    public static void main(String[] args) {
        Library ucb = new Library("UCB-CBBA", "Biblioteca Central");

        Professor mauricio = new Professor("123", "Mauricio", "m@ucb.edu.bo", "123");
        Student pepe = new Student("456", "Pepe", "p@ucb.edu.bo", "456");
        Student ana = new Student("789", "Ana", "a@ucb.edu.bo", "789");

        Book b1 = new Book("B1", "Java Básico", "Autor A");
        Book b2 = new Book("B2", "POO en Java", "Autor B");
        Book b3 = new Book("B3", "Clean Code", "Robert Martin");
        Book b4 = new Book("B4", "Estructuras de Datos", "Autor C");

        ucb.registerUser(mauricio);
        ucb.registerUser(pepe);
        ucb.registerUser(ana);
        ucb.registerBook(b1);
        ucb.registerBook(b2);
        ucb.registerBook(b3);
        ucb.registerBook(b4);

        ucb.loanBook(pepe, b1);
        ucb.loanBook(pepe, b2);
        ucb.loanBook(mauricio, b3);

        ucb.loanBook(ana, b1);

        System.out.println("\n--- Reporte de Préstamos ---");
        for (User u : ucb.getUsers()) {
            System.out.print(u.getName() + " tiene prestados los libros: ");
            if (u instanceof Student) {
                for (Book b : ((Student) u).getBorrowedBooks()) System.out.print("[" + b.getTitle() + "] ");
            } else if (u instanceof Professor) {
                for (Book b : ((Professor) u).getBorrowedBooks()) System.out.print("[" + b.getTitle() + "] ");
            }
            System.out.println();
        }
    }
}