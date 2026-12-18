package PracticeProblems.arrays;

import java.util.Arrays;

/**
 * Topic: Array and Number Problems
 * Q03. Find the second smallest element.
 */
public class Q03_FindSecondSmallestElement {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 10, 4, 5, 6, 1 };

        int secondSmallestElement = Arrays.stream(arr).distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .orElseThrow();

        System.out.println(secondSmallestElement); // 2
    }
}
