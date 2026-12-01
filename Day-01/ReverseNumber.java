import java.util.Scanner;

/**
 * Day 01 - Problem 1 (Easy): Reverse a Number
 *
 * Reverses the digits of an integer using loops, modulus (%), and division (/)
 * without converting the number into a String.
 *
 * Time Complexity: O(d), where d is the number of digits in the number (O(log10(|n|))).
 * Space Complexity: O(1), uses only a constant amount of extra memory.
 */
public class ReverseNumber {

    /**
     * Reverses the digits of the given integer.
     * Uses a long accumulator to prevent 32-bit integer overflow for large inputs.
     *
     * @param num the integer to reverse
     * @return the reversed number as a long
     */
    public static long reverseNumber(int num) {
        long reversed = 0;

        // Extract digits from right to left until no digits remain
        while (num != 0) {
            int lastDigit = num % 10;          // Gets the last digit (preserves sign for negatives)
            reversed = reversed * 10 + lastDigit; // Shifts existing digits left and appends lastDigit
            num /= 10;                         // Removes the last digit
        }

        return reversed;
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
        long result = reverseNumber(number);

        System.out.println("Reversed Number: " + result);
        scanner.close();
    }
}
