package PracticeProblems.arrays;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Topic: Array and Number Problems
 * Q08. Find numbers occurring more than once (with their count).
 */
public class Q08_NumbersOccurringMoreThanOnce {
    public static void main(String[] args) {
        int[] arr = { 5, 3, 5, 1, 3, 5, 7, 9, 9 };

        // Same idea as Q05, but keep the count too: number -> how many times it occurs
        Map<Integer, Long> repeated = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(n -> n, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, TreeMap::new));

        System.out.println(repeated); // {3=2, 5=3, 9=2}
    }
}
