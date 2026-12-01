public class PowerRecursion {
    public static int power(int base, int exponent) {
        // Base case: any number raised to the power 0 is 1
        if (exponent == 0) {
            return 1;
        }
        // Recursive step: base^exponent = base * base^(exponent - 1)
        return base * power(base, exponent - 1);
    }

    public static void main(String[] args) {
        int base = 3;
        int exponent = 4;
        System.out.println(base + "^" + exponent + " = " + power(base, exponent)); // Output: 81
    }
}
