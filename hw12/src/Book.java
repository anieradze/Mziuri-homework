public class Book {
    private String title;
    private int pages;
    private String author;
    private boolean hardCover;

    public Book(String title, int pages, String author, boolean hardCover) {
        this.title = title;
        this.pages = pages;
        this.author = author;
        this.hardCover = hardCover;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isHardCover() {
        return hardCover;
    }

    public void read() {
        System.out.println("მე ვკითხულობ " + title + " წიგნს");
    }

    @Override
    public String toString() {
        return "სათაური: " + title +
                ", გვერდები: " + pages +
                ", ავტორი: " + author +
                ", მყარი ყდა: " + hardCover;
    }
}
