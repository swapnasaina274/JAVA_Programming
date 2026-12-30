// Parent class
class UseOfSuper {
    String name;
    int age;

    // Parent constructor
    UseOfSupe(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Parent method
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Child class
class Teacher extends UseOfSupe {
    String subject;

    // Child constructor
    Teacher(String name, int age, String subject) {
        // 1. Use super() to call the parent class constructor
        // Note: super() must always be the first statement in the constructor
        super(name, age);
        this.subject = subject;
    }

    // Overriding the parent method
    @Override
    void displayInfo() {
        // 2. Use super to access and execute the parent class method
        super.displayInfo();
        System.out.println("Subject: " + subject);
    }
}

// Main class to run the program
public class Main {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Ananya Sharma", 34, "Computer Science");
        teacher.displayInfo();
    }
}
