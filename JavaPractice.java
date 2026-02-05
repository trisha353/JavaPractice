public class JavaPractice {

    // Method to calculate sum using a loop
    public static int calculateSum(int[] numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    // Method to calculate average as decimal
    public static double calculateAverage(int sum, int count) {
        return (double) sum / count;
    }

    public static void main(String[] args) {

        // Store name and NIM
        String name = "Trisha Patel";
        String nim = "2902711162";

        // Array of 5 different integers
        int[] numbers = {12, 18, 25, 30, 35};

        // Print name and NIM in required format
        System.out.println("Name: " + name);
        System.out.println("NIM: " + nim)

        // Calculate and print sum
        int sum = calculateSum(numbers);
        System.out.println("Sum: " + sum);

        // Calculate and print average (decimal)
        double average = calculateAverage(sum, numbers.length);
        System.out.println("Average: " + average);
    }
}

