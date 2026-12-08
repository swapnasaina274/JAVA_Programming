// Superclass (Parent class)
class Person {
    String name;
    int age;

    // Constructor to initialize Person attributes
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display Person details
    public void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Subclass (Child class) inheriting from Person
class Student extends Person {
    int rollNumber;
    String course;

    // Constructor to initialize both Person and Student attributes
    public Student(String name, int age, int rollNumber, String course) {
        super(name, age); // Calls the parent class (Person) constructor
        this.rollNumber = rollNumber;
        this.course = course;
    }

    // Method to display complete Student details
    public void displayStudent() {
        displayPerson(); // Calls inherited method from Person
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Course: " + course);
    }
}

// Main class to test the inheritance
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Aarav Sharma", 20, 101, "Computer Science");
        s1.displayStudent();
    }
}
