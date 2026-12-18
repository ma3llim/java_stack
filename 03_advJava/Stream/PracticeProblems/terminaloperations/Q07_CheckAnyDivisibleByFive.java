package PracticeProblems.terminaloperations;

import java.util.Arrays;

/**
 * Topic: Terminal Operations and Optional
 * Q07. Check whether any number is divisible by 5.
 */
public class Q07_CheckAnyDivisibleByFive {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        System.out.println(Arrays.stream(arr).anyMatch(x -> x % 5 == 0));
    }
}
