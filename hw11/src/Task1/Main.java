package Task1;

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager(
                "Ani", "Eradze", 16, 101, 201
        );

        System.out.println("Manager: " + manager.getName());
        System.out.println("Surname: " + manager.getSurname());
        System.out.println("Age: " + manager.getAge());
        System.out.println("Employee ID: " + manager.getEmployeeID());
        System.out.println("Manager ID: " + manager.getManagerID());
    }
}