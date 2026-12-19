public class ScienceBook extends Book {
    private String scienceField;

    public ScienceBook(String title, int pages, String author,
                       boolean hardCover, String scienceField) {
        super(title, pages, author, hardCover);
        this.scienceField = scienceField;
    }

    @Override
    public String toString() {
        return "სამეცნიერო წიგნი: " + super.toString() +
                ", მეცნიერების სფერო: " + scienceField;
    }
}
