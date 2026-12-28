public class Employee {
    // Private data members (hidden from outside classes)
    private String name;
    private double salary;

    // Constructor
    public Employee(String name, double salary) {
        this.name = name;
        setSalary(salary); // Uses setter to apply validation
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for salary
    public double getSalary() {
        return salary;
    }

    // Setter for salary with validation
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Error: Salary cannot be negative.");
        }
    }

    // Main method to test the Employee class
    public static void main(String[] args) {
        Employee emp = new Employee("Aarav Sharma", 55000.0);

        // Accessing data via getters
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Initial Salary: ₹" + emp.getSalary());

        // Modifying data via setters
        emp.setName("Aarav K. Sharma");
        emp.setSalary(62000.0);

        System.out.println("Updated Name: " + emp.getName());
        System.out.println("Updated Salary: ₹" + emp.getSalary());

        // Attempting to set an invalid salary
        emp.setSalary(-5000.0);
    }
}