package PracticeProblems.fundamentals;

import java.util.Arrays;

/**
 * Topic: Stream Fundamentals (intermediate operations)
 * Q09. Find the first three elements.
 */
public class Q09_FindFirstThreeElements {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50, 60 };
        int[] obj = Arrays.stream(arr).limit(3).toArray();

        System.out.println(Arrays.toString(obj));
    }
}
