package PracticeProblems.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Topic: Array and Number Problems
 * Q05. Find duplicate numbers.
 */
public class Q05_FindDuplicateNumbers {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 4, 5, 6, 6, 6 };

        // Approach 1: count with groupingBy, keep the keys whose count > 1
        List<Integer> duplicates = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(n -> n, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println(duplicates); // [4, 6]

        // Approach 2: Set.add() returns false when the element is already present
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates2 = Arrays.stream(arr)
                .boxed()
                .filter(n -> !seen.add(n))
                .collect(Collectors.toSet());
        System.out.println(duplicates2); // [4, 6]
    }
}
