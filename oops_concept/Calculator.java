class Calculator {

    // 1. Method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // 2. Overloaded method to add three integers
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // 3. Overloaded method to add two double values
    public double add(double a, double b) {
        return a + b;
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Calling the method with two integers
        System.out.println("Sum of 2 integers (10 + 20): " + calc.add(10, 20));

        // Calling the method with three integers
        System.out.println("Sum of 3 integers (10 + 20 + 30): " + calc.add(10, 20, 30));

        // Calling the method with two doubles
        System.out.println("Sum of 2 doubles (12.5 + 7.3): " + calc.add(12.5, 7.3));
    }
}
