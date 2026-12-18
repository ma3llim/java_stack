package PracticeProblems.terminaloperations;

import java.util.Arrays;

/**
 * Topic: Terminal Operations and Optional
 * Q03. Calculate the sum.
 */
public class Q03_CalculateSum {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        int sum = Arrays.stream(arr).reduce(0, (a, b) -> a + b);

        System.out.println(sum);
    }
}
