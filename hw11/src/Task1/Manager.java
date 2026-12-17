package Task1;

public class Manager extends Employee {
    private int managerID;

    public Manager(String name, String surname, int age,
                   int employeeID, int managerID) {
        super(name, surname, age, employeeID);
        this.managerID = managerID;
    }

    public int getManagerID() {
        return managerID;
    }

    public void setManagerID(int managerID) {
        this.managerID = managerID;
    }
}