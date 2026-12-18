package PracticeProblems.terminaloperations;

import java.util.Arrays;

/**
 * Topic: Terminal Operations and Optional
 * Q06. Check whether all numbers are positive.
 */
public class Q06_CheckAllNumbersPositive {
    public static void main(String[] args) {
        int[] arr = { 2, 4, 6, 9, 15 };

        System.out.println(Arrays.stream(arr).allMatch(x -> x > 0));
    }
}
