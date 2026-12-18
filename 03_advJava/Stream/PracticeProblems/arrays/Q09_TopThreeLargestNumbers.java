package PracticeProblems.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * Topic: Array and Number Problems
 * Q09. Find the top three largest numbers.
 */
public class Q09_TopThreeLargestNumbers {
    public static void main(String[] args) {
        int[] arr = { 10, 50, 20, 40, 30, 50 };
        System.out.println(
                Arrays.stream(arr)
                        .distinct()
                        .boxed()
                        .sorted(Comparator.reverseOrder())
                        .limit(3)
                        .collect(Collectors.toList())

        );
    }
}
