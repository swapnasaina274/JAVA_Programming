public class FibonacciRecursion {

    // Recursive method to calculate the nth Fibonacci number
    public static int fibonacci(int n) {
        // Base cases: return 0 for 0, and 1 for 1
        if (n <= 1) {
            return n;
        }
        // Recursive call
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int count = 10; // Number of terms to print

        System.out.print("Fibonacci Series: ");
        for (int i = 0; i < count; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
