// Base class
class Shape {
    public double area() {
        System.out.println("Calculating area of a generic shape...");
        return 0.0;
    }
}

// Subclass 1: Circle
class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

// Subclass 2: Rectangle
class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }
}

// Subclass 3: Triangle
class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }
}

// Main class to test runtime polymorphism
public class ShapeAreaDemo {
    public static void main(String[] args) {
        // Parent class references pointing to child class objects
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        Shape triangle = new Triangle(3.0, 8.0);

        System.out.printf("Circle Area: %.2f%n", circle.area());
        System.out.printf("Rectangle Area: %.2f%n", rectangle.area());
        System.out.printf("Triangle Area: %.2f%n", triangle.area());
    }
}
