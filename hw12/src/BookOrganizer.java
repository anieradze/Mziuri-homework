public class BookOrganizer extends LibraryEmployee {

    public BookOrganizer(String firstName, String lastName, int id) {
        super(firstName, lastName, id);
    }

    @Override
    public String toString() {
        return "წიგნების დამლაგებელი: " + super.toString();
    }
}
