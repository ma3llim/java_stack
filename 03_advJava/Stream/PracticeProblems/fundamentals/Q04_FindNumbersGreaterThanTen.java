package PracticeProblems.fundamentals;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Topic: Stream Fundamentals (intermediate operations)
 * Q04. Find numbers greater than 10.
 */
public class Q04_FindNumbersGreaterThanTen {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 10, 12, 15, 4, 8, 45, 78, 12, 50, 56, 44 };

        List<Integer> tenGreater1 = Arrays.stream(arr).filter(x -> x > 10).boxed().collect(Collectors.toList());
        System.out.println(tenGreater1);

        int[] tenGreater2 = Arrays.stream(arr).filter(x -> x > 10).toArray();
        System.out.println(Arrays.toString(tenGreater2));
    }
}
