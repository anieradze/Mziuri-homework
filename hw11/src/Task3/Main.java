package Task3;

public class Main {
    public static void main(String[] args) {
        Product[] products = {
                new Milk(4.5, "2027-01-10", 1.0),
                new Cake(12.0, "2026-12-25", 500),
                new Sandwich(7.5, "2026-12-20", 15),
                new Milk(6.0, "2027-01-15", 2.0)
        };

        Shop shop = new Shop(products);

        System.out.println("\nSHOP PRODUCTS:");

        for (Product product : shop.getProducts()) {
            System.out.println("Price: " + product.getPrice());
            System.out.println("Expiration: " + product.getExpirationDate());
            System.out.println("-------------------");
        }
    }
}
