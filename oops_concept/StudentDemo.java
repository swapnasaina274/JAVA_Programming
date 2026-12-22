// 1. Define the Student class
class Student {
    // Attributes (Instance Variables)
    String name;
    int rollNumber;
    double marks;

    // Constructor to initialize the attributes
    Student(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("---------------------------");
    }
}

// 2. Main class to create objects and run the program
public class StudentDemo {
    public static void main(String[] args) {
        // Creating multiple Student objects using the 'new' keyword
        Student student1 = new Student("Aarav Sharma", 101, 88.5);
        Student student2 = new Student("Priya Patel", 102, 92.0);
        Student student3 = new Student("Rohan Das", 103, 76.5);

        // Calling the method on each object to display their details
        System.out.println("--- Student Details ---");
        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
    }
}