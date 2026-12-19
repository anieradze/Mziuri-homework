public class BookIssuer extends LibraryEmployee {
    private String startTime;
    private String endTime;

    public BookIssuer(String firstName, String lastName, int id,
                      String startTime, String endTime) {
        super(firstName, lastName, id);
        this.startTime = startTime;
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "წიგნების გამცემი: " + super.toString() +
                ", სამუშაო საათები: " + startTime + "-" + endTime;
    }
}
