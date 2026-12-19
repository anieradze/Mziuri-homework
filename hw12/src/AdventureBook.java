public class AdventureBook extends Book {

    public AdventureBook(String title, int pages, String author,
                         boolean hardCover) {
        super(title, pages, author, hardCover);
    }

    @Override
    public String toString() {
        return "სათავგადასავლო წიგნი: " + super.toString();
    }
}
