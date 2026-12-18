package PracticeProblems.terminaloperations;

import java.util.Arrays;

/**
 * Topic: Terminal Operations and Optional
 * Q05. Count even numbers.
 */
public class Q05_CountEvenNumbers {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        System.out.println(Arrays.stream(arr).filter(x -> x % 2 == 0).count());
    }
}
