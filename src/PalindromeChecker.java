import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check palindrome: ");
        String input = scanner.nextLine();
        scanner.close();

        // normalize: remove non-letter/digits and make lower-case
        String normalized = input.replaceAll("[^A-Za-z0-9]", "").toLowerCase();

        // check palindrome
        int i = 0, j = normalized.length() - 1;
        boolean isPalindrome = true;
        while (i < j) {
            if (normalized.charAt(i) != normalized.charAt(j)) {
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }

        if (isPalindrome) System.out.println("It's a palindrome.");
        else System.out.println("Not a palindrome.");
    }
}