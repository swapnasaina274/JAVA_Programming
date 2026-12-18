class EmployeeThis {
    // 1. Instance Variables
    private int empId;
    private String empName;
    private double salary;

    // 2. Parameterized Constructor using 'this' to resolve shadowing
    public Employee(int empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    // 3. Display Method
    public void displayDetails() {
        System.out.println("Employee ID: " + this.empId);
        System.out.println("Employee Name: " + this.empName);
        System.out.println("Salary: $" + this.salary);
        System.out.println("-------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        // 4. Creating Employee objects and displaying their details
        Employee emp1 = new Employee(101, "Priya Sharma", 65000.0);
        Employee emp2 = new Employee(102, "Rahul Verma", 72000.0);

        emp1.displayDetails();
        emp2.displayDetails();
    }
}
