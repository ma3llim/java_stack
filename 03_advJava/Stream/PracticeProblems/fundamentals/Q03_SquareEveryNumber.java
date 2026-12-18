package PracticeProblems.fundamentals;

import java.util.Arrays;

/**
 * Topic: Stream Fundamentals (intermediate operations)
 * Q03. Square every number.
 */
public class Q03_SquareEveryNumber {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        Arrays.stream(arr).forEach(x -> System.out.println(x * x));
    }
}
