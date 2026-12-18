package PracticeProblems.fundamentals;

import java.util.Arrays;

/**
 * Topic: Stream Fundamentals (intermediate operations)
 * Q08. Find the first element.
 */
public class Q08_FindFirstElement {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };

        int num = Arrays.stream(arr).findFirst().orElse(-1);

        System.out.println(num);
    }
}
