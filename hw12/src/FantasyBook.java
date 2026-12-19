public class FantasyBook extends Book {
    private String country;

    public FantasyBook(String title, int pages, String author,
                       boolean hardCover, String country) {
        super(title, pages, author, hardCover);
        this.country = country;
    }

    @Override
    public String toString() {
        return "ფენტეზის წიგნი: " + super.toString() +
                ", მითოლოგიური პერსონაჟების ქვეყანა: " + country;
    }
}
