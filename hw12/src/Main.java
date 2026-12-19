public class Main {
    public static void main(String[] args) {
        Book book1 = new AdventureBook(
                "განძის კუნძული", 250, "რობერტ ლუის სტივენსონი", true);

        Book book2 = new ScienceBook(
                "ფიზიკის საფუძვლები", 300, "ალბერტ აინშტაინი", false, "ფიზიკა");

        Book book3 = new FantasyBook(
                "ჰობიტი", 310, "ჯ. რ. რ. ტოლკინი", true, "ინგლისი");

        Book book4 = new AdventureBook(
                "რობინზონ კრუზო", 280, "დანიელ დეფო", false);

        Book[] books = {book1, book2, book3, book4};


        Library library = new Library("ცენტრალური ბიბლიოთეკა",
                new LibraryEmployee[4], books);


        LibraryEmployee employee1 =
                new BookOrganizer("გიორგი", "გიორგაძე", 101);

        LibraryEmployee employee2 =
                new BookIssuer("ნიკა", "ნიკოლაძე", 102, "09:00", "17:00");

        LibraryEmployee employee3 =
                new SilenceController("ანა", "ანდღულაძე", 103, 8.5);

        LibraryEmployee employee4 =
                new BookAdvisor("მარიამი", "მაისურაძე", 104, 9.5, library);


        LibraryEmployee[] employees = {
                employee1, employee2, employee3, employee4
        };

        library = new Library("ცენტრალური ბიბლიოთეკა", employees, books);

        System.out.println(library);

        BookAdvisor advisor = new BookAdvisor(
                "მარიამი", "მაისურაძე", 104, 9.5, library);

        System.out.println("\nმრჩევლის რეკომენდაცია:");

        Book recommendedBook = advisor.recommendBook();

        if (recommendedBook != null) {
            System.out.println(recommendedBook);
        }

        System.out.println();
        recommendedBook.read();
    }
}
