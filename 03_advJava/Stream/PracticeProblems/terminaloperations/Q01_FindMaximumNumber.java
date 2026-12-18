package PracticeProblems.terminaloperations;

import java.util.Arrays;

/**
 * Topic: Terminal Operations and Optional
 * Q01. Find maximum number.
 */
public class Q01_FindMaximumNumber {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        int max = Arrays.stream(arr).max().getAsInt();

        System.out.println(max);
    }
}
