public class SumCalculator {

    // Method using varargs to accept 0 or more integers
    public static int sum(int... numbers) {
        int total = 0;
        
        // Treat 'numbers' just like a standard int[] array
        for (int num : numbers) {
            total += num;
        }
        
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Sum of 3 numbers: " + sum(10, 20, 30));         // Output: 60
        System.out.println("Sum of 5 numbers: " + sum(1, 2, 3, 4, 5));      // Output: 15
        System.out.println("Sum of 0 numbers: " + sum());                   // Output: 0
        
        // You can also pass an existing array directly
        int[] myArray = {5, 10, 15};
        System.out.println("Sum of array: " + sum(myArray));                // Output: 30
    }
}
