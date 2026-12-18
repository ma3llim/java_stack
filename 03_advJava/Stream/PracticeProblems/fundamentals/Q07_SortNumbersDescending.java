package PracticeProblems.fundamentals;

import java.util.Arrays;

/**
 * Topic: Stream Fundamentals (intermediate operations)
 * Q07. Sort numbers in descending order.
 */
public class Q07_SortNumbersDescending {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 7, 3, 8, 4, 6 };

        int[] desOrder = Arrays.stream(arr).boxed().sorted((a, b) -> b - a).mapToInt(x -> x).toArray();
        System.out.println(Arrays.toString(desOrder));
    }
}
