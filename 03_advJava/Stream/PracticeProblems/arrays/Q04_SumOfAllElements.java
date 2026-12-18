package PracticeProblems.arrays;

import java.util.Arrays;

/**
 * Topic: Array and Number Problems
 * Q04. Find the sum of all elements.
 */
public class Q04_SumOfAllElements {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 10, 4, 5, 6 };
        System.out.println(
                Arrays.stream(arr).reduce(0, (a, b) -> a + b));
    }
}
