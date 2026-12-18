package PracticeProblems.arrays;

import java.util.Arrays;

/**
 * Topic: Array and Number Problems
 * Q01. Find the largest element.
 */
public class Q01_FindLargestElement {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };

        System.out.println(Arrays.stream(arr).max().getAsInt());
    }
}
