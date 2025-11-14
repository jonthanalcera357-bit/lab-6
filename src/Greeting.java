import java.util.Scanner;

public class Greeting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter your age: ");
        // validate integer input
        int age = 0;
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                age = Integer.parseInt(line);
                break;
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter a valid age: ");
            }
        }

        System.out.printf("Hello, %s! You are %d years old.%n", name, age);

        scanner.close();
    }
}