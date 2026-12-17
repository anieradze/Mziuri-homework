package Task2;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5);

        System.out.println("\nCircle area: " + circle.getArea());
        System.out.println("Circle perimeter: " + circle.getPerimeter());

        Rectangle rectangle = new Rectangle(10, 5);

        System.out.println("\nRectangle area: " + rectangle.getArea());
        System.out.println("Rectangle perimeter: " + rectangle.getPerimeter());
        System.out.println("Rectangle diagonal: " + rectangle.getDiagonal());

        Triangle triangle = new Triangle(3, 4, 5);

        System.out.println("\nTriangle area: " + triangle.getArea());
        System.out.println("Triangle perimeter: " + triangle.getPerimeter());
    }
}