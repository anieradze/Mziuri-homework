package Task1;

public class Employee extends Person {
    private int employeeID;

    public Employee(String name, String surname, int age, int employeeID) {
        super(name, surname, age);
        this.employeeID = employeeID;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }
}