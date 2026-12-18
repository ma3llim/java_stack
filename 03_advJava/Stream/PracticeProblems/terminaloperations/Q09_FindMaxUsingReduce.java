package PracticeProblems.terminaloperations;

import java.util.Arrays;

/**
 * Topic: Terminal Operations and Optional
 * Q09. Find the maximum number using reduce().
 */
public class Q09_FindMaxUsingReduce {
    public static void main(String[] args) {
        int[] arr = { 10, 25, 40, 55, 60, 30, 80 };
        System.out.println(Arrays.stream(arr).reduce(Integer.MIN_VALUE, (a, b) -> a > b ? a : b));
    }
}
