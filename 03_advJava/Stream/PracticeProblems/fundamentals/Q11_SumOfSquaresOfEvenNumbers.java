package PracticeProblems.fundamentals;

import java.util.Arrays;

/**
 * Topic: Stream Fundamentals (intermediate operations)
 * Q11. Find the sum of squares of even numbers.
 */
public class Q11_SumOfSquaresOfEvenNumbers {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50, 60 };

        int sum = Arrays.stream(arr).filter(x -> x % 2 == 0).map(x -> x * x).reduce(0, (a, b) -> a + b);
        System.out.println(sum);
    }
}
