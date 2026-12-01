# Day 01 — Number Manipulation & Array Traversal

## Problems Covered

1. [Reverse a Number](./ReverseNumber.java) (Easy)
2. [Check Palindrome Number](./PalindromeNumber.java) (Easy)
3. [Find Second Largest Distinct Element](./SecondLargestElement.java) (Complex)

---

## 1. Reverse a Number

### Problem Statement
Given an integer, reverse its digits using loops, modulus (`%`), and division (`/`), without converting the number into a `String`.

### Approach
1. Initialize `reversed = 0` (using `long` so reversing large 32-bit integers does not overflow).
2. Loop while `num != 0`:
   - Extract the last digit using `num % 10`.
   - Append the digit to `reversed` via `reversed = reversed * 10 + digit`.
   - Remove the last digit from `num` using `num /= 10`.
3. Return `reversed` (this naturally preserves the sign for negative integers as well).

### Concepts Used
- `while` loop
- Modulus (`%`) and integer division (`/`) operators
- Integer overflow awareness (`long` accumulator)
- `Scanner` for user input

### Complexity Analysis
- **Time Complexity:** `O(d)`, where `d` is the number of digits in the integer (`O(log10(|n|))`).
- **Space Complexity:** `O(1)` constant auxiliary space.

### Sample Inputs and Outputs
- **Normal Case:**
  - Input: `12345`
  - Output: `Reversed Number: 54321`
- **Edge Cases:**
  - Input: `0` -> Output: `Reversed Number: 0`
  - Input: `1200` -> Output: `Reversed Number: 21`
  - Input: `-123` -> Output: `Reversed Number: -321`

---

## 2. Check Palindrome Number

### Problem Statement
Given an integer, determine whether it is a palindrome (reads the same forwards and backwards) without converting it into a `String`.

### Approach
1. Negative numbers cannot be palindromes (due to the leading `-` sign), so immediately return `false` if `num < 0`.
2. Any non-zero number ending in `0` cannot be a palindrome, so return `false` if `num != 0 && num % 10 == 0`.
3. Store a copy of `num` in `original`, reverse the digits using modulus and division (`long reversed = 0`), and compare `original == reversed`.

### Concepts Used
- Conditional checks for edge cases
- `while` loop, modulus (`%`), and division (`/`)
- `Scanner` for user input

### Complexity Analysis
- **Time Complexity:** `O(d)`, where `d` is the number of digits (`O(log10(n))`).
- **Space Complexity:** `O(1)` constant auxiliary space.

### Sample Inputs and Outputs
- **Normal Case:**
  - Input: `121`
  - Output: `Palindrome`
- **Edge Cases:**
  - Input: `123` -> Output: `Not a Palindrome`
  - Input: `0` -> Output: `Palindrome`
  - Input: `-121` -> Output: `Not a Palindrome`
  - Input: `10` -> Output: `Not a Palindrome`

---

## 3. Find Second Largest Distinct Element

### Problem Statement
Given an array of integers, find the second largest **distinct** element without using built-in sorting methods. Use an optimized single-traversal approach and handle duplicates as well as invalid arrays.

### Approach
1. Validate the array: if `arr == null` or `arr.length < 2`, no second largest element exists.
2. Maintain two `Integer` variables initialized to `null`: `largest` and `secondLargest` (using `null` instead of `Integer.MIN_VALUE` ensures arrays containing `Integer.MIN_VALUE` are handled accurately).
3. Traverse the array once:
   - If `largest == null || num > largest`: shift `largest` into `secondLargest` (when `largest != null`), and update `largest = num`.
   - Else if `num < largest && (secondLargest == null || num > secondLargest)`: update `secondLargest = num`.
4. Return `secondLargest` (`null` if all elements are identical or the array is invalid).

### Concepts Used
- Single-pass array traversal
- State tracking with two variables (`largest` and `secondLargest`)
- Handling duplicates, negative values, and invalid inputs
- `Scanner` for user input

### Complexity Analysis
- **Time Complexity:** `O(n)`, where `n` is the length of the array (single traversal).
- **Space Complexity:** `O(1)` constant auxiliary space.

### Sample Inputs and Outputs
- **Normal Case:**
  - Input: `n = 5`, elements = `[10, 25, 5, 40, 30]`
  - Output: `Second Largest Distinct Element: 30`
- **Edge Cases:**
  - Duplicates of largest (`[40, 40, 30, 10]`) -> Output: `Second Largest Distinct Element: 30`
  - All equal (`[7, 7, 7]`) -> Output: `No second largest distinct element exists.`
  - Negative numbers (`[-10, -25, -5, -5]`) -> Output: `Second Largest Distinct Element: -10`
  - Invalid size (`n < 2`) -> Output: `Invalid array: at least 2 elements are required.`
