public class SumRecursion {
    public static void main(String[] args) {
        int n = 5;
        int result = sumOfNumbers(n);
        System.out.println("Sum from 1 to " + n + " is: " + result);
    }

    public static int sumOfNumbers(int n) {
        // Base case: stop recursion when n reaches 1 (or 0)
        if (n <= 1) {
            return n;
        }
        // Recursive step: add current n to the sum of (n - 1)
        return n + sumOfNumbers(n - 1);
    }
}
