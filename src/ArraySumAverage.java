import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numbers = new double[5];

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.printf("Number %d: ", i + 1);
            while (true) {
                String line = scanner.nextLine().trim();
                try {
                    numbers[i] = Double.parseDouble(line);
                    break;
                } catch (NumberFormatException e) {
                    System.out.print("Invalid number. Try again: ");
                }
            }
        }

        double sum = 0;
        for (double num : numbers) sum += num;
        double average = sum / numbers.length;

        System.out.printf("Sum = %.2f%nAverage = %.2f%n", sum, average);
        scanner.close();
    }
}