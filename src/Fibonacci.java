import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many Fibonacci terms do you want? ");
        int n = Integer.parseInt(scanner.nextLine().trim());

        if (n <= 0) {
            System.out.println("Enter a positive number.");
            scanner.close();
            return;
        }

        long a = 0, b = 1;
        System.out.print("Fibonacci series: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + (i == n ? "" : ", "));
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
        scanner.close();
    }
}
