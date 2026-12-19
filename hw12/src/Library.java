import java.util.Arrays;

public class Library {
    private String name;
    private LibraryEmployee[] employees;
    private Book[] books;

    public Library(String name, LibraryEmployee[] employees, Book[] books) {
        this.name = name;
        this.employees = employees;
        this.books = books;
    }

    public String getName() {
        return name;
    }

    public Book[] getBooks() {
        return books;
    }

    public LibraryEmployee[] getEmployees() {
        return employees;
    }

    @Override
    public String toString() {
        return "ბიბლიოთეკა: " + name +
                "\nთანამშრომლები: " + Arrays.toString(employees) +
                "\nწიგნები: " + Arrays.toString(books);
    }
}
