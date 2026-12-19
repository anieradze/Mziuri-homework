import java.util.Random;

public class BookAdvisor extends LibraryEmployee {
    private double rating;
    private Library library;

    public BookAdvisor(String firstName, String lastName, int id,
                       double rating, Library library) {
        super(firstName, lastName, id);
        this.rating = rating;
        this.library = library;
    }

    public Book recommendBook() {
        Book[] books = library.getBooks();

        if (books == null || books.length == 0) {
            return null;
        }

        Random random = new Random();
        return books[random.nextInt(books.length)];
    }

    @Override
    public String toString() {
        return "წიგნების მრჩეველი: " + super.toString() +
                ", რეიტინგი: " + rating +
                ", ბიბლიოთეკა: " + library.getName();
    }
}
