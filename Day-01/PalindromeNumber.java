import java.util.Scanner;

/**
 * Day 01 - Problem 2 (Easy): Check Palindrome Number
 *
 * Determines whether a given integer is a palindrome without converting it
 * into a String.
 *
 * Time Complexity: O(d), where d is the number of digits in the number (O(log10(n))).
 * Space Complexity: O(1), uses only a constant amount of extra memory.
 */
public class PalindromeNumber {

    /**
     * Checks if the given integer reads the same forwards and backwards.
     *
     * @param num the integer to check
     * @return true if num is a palindrome, false otherwise
     */
    public static boolean isPalindrome(int num) {
        // Negative numbers are not palindromes because of the '-' sign.
        // Non-zero numbers ending in 0 cannot be palindromes (no leading zeros in integers).
        if (num < 0 || (num != 0 && num % 10 == 0)) {
            return false;
        }

        int original = num;
        long reversed = 0; // long prevents overflow when reversing large 32-bit integers

        while (num > 0) {
            int lastDigit = num % 10;
            reversed = reversed * 10 + lastDigit;
            num /= 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid 32-bit integer.");
            scanner.close();
            return;
        }

        int number = scanner.nextInt();

        if (isPalindrome(number)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }

        scanner.close();
    }
}
