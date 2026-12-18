package PracticeProblems.terminaloperations;

import java.util.Arrays;

/**
 * Topic: Terminal Operations and Optional
 * Q08. Find the first number greater than 50.
 */
public class Q08_FindFirstNumberGreaterThanFifty {
    public static void main(String[] args) {
        int[] arr = { 10, 25, 40, 55, 60, 30, 80 };
        System.out.println(Arrays.stream(arr).filter(x -> x > 50).findFirst().orElse(0));
    }
}
