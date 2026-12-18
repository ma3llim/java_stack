package PracticeProblems.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Topic: Array and Number Problems
 * Q06. Find missing numbers (in the expected range start..end).
 */
public class Q06_FindMissingNumbers {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 6, 7, 9 };
        int start = 1;
        int end = 10;

        Set<Integer> set = Arrays.stream(arr).boxed().collect(Collectors.toSet());

        List<Integer> missing = IntStream.rangeClosed(start, end)
                .filter(n -> !set.contains(n))
                .boxed().toList();

        System.out.println(missing);
    }
}
