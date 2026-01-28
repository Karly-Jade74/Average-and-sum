public class Main {
    public static double[] averageAndSum(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return new double[]{0.0, 0.0}; // Handle empty array case
        }
        
        double sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        
        double average = sum / numbers.length;
        return new double[]{average, sum};
    }
    
    public static void main(String[] args) {
        // Test cases
        int[] myArray1 = {1, 2, 3, 4, 5};
        int[] myArray2 = {3, 7, 6, 2, 9, 0, 4, 8};
        int[] myArray3 = {1, 1, 1};
        
        // Printing results
        System.out.println(java.util.Arrays.toString(averageAndSum(myArray1))); // Expected: [3.0, 15.0]
        System.out.println(java.util.Arrays.toString(averageAndSum(myArray2))); // Expected: [4.875, 39.0]
        System.out.println(java.util.Arrays.toString(averageAndSum(myArray3))); // Expected: [1.0, 3.0]
    }
}
