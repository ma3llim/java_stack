package PracticeProblems.terminaloperations;

import java.util.Arrays;

/**
 * Topic: Terminal Operations and Optional
 * Q02. Find minimum number.
 */
public class Q02_FindMinimumNumber {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 4, 5, 6, 1 };
        int min = Arrays.stream(arr).min().getAsInt();

        System.out.println(min);
    }
}
