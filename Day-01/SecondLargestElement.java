import java.util.Scanner;

/**
 * Day 01 - Problem 3 (Complex): Find Second Largest Distinct Element
 *
 * Finds the second largest distinct element in an integer array using a single
 * traversal without any built-in sorting methods. Handles duplicates, negative
 * numbers, and invalid arrays.
 *
 * Time Complexity: O(n), where n is the number of elements in the array.
 * Space Complexity: O(1), uses only two tracking variables regardless of array size.
 */
public class SecondLargestElement {

    /**
     * Returns the second largest distinct integer in the array, or null if the
     * array is invalid or does not contain at least two distinct elements.
     *
     * @param arr the input integer array
     * @return the second largest distinct element, or null if unavailable
     */
    public static Integer findSecondLargest(int[] arr) {
        // Invalid or too-small array cannot have a second largest element
        if (arr == null || arr.length < 2) {
            return null;
        }

        // Using null instead of Integer.MIN_VALUE safely handles arrays containing Integer.MIN_VALUE
        Integer largest = null;
        Integer secondLargest = null;

        for (int num : arr) {
            if (largest == null || num > largest) {
                // Shift current largest down before updating largest
                if (largest != null) {
                    secondLargest = largest;
                }
                largest = num;
            } else if (num < largest && (secondLargest == null || num > secondLargest)) {
                // Ignore duplicates of largest (num == largest) and update secondLargest
                secondLargest = num;
            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Array size must be an integer.");
            scanner.close();
            return;
        }

        int size = scanner.nextInt();
        if (size < 2) {
            System.out.println("Invalid array: at least 2 elements are required.");
            scanner.close();
            return;
        }

        int[] arr = new int[size];
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. All array elements must be integers.");
                scanner.close();
                return;
            }
            arr[i] = scanner.nextInt();
        }

        Integer result = findSecondLargest(arr);
        if (result == null) {
            System.out.println("No second largest distinct element exists.");
        } else {
            System.out.println("Second Largest Distinct Element: " + result);
        }

        scanner.close();
    }
}
