package PracticeProblems.fundamentals;

import java.util.Arrays;

/**
 * Topic: Stream Fundamentals (intermediate operations)
 * Q10. Skip the first two elements.
 */
public class Q10_SkipFirstTwoElements {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50, 60 };
        int[] obj = Arrays.stream(arr).skip(2).toArray();

        System.out.println(Arrays.toString(obj));
    }
}
