package PracticeProblems.fundamentals;

import java.util.Arrays;

/**
 * Topic: Stream Fundamentals (intermediate operations)
 * Q05. Remove duplicate elements.
 */
public class Q05_RemoveDuplicateElements {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 3, 4, 4, 5, 1, 6, 6, 7 };

        Arrays.stream(arr).distinct().forEach(x -> System.out.print(x + " "));
    }
}
