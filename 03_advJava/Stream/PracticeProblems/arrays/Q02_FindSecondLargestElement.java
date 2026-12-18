package PracticeProblems.arrays;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Topic: Array and Number Problems
 * Q02. Find the second largest element.
 */
public class Q02_FindSecondLargestElement {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 10, 4, 5, 6, 10 };

        // distinct() matters: without it {10, 10} would give 10 as the "second largest"
        int secondLargestElement = Arrays.stream(arr).distinct().boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();

        System.out.println(secondLargestElement); // 6
    }
}
