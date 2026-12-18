package PracticeProblems.collectors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Topic: Collectors
 * Q10. Find duplicate elements using frequency counting.
 */
public class Q10_FindDuplicatesByFrequency {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5));
        Map<Integer, Long> frequentMap = list.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()));
        List<Integer> duplicates = frequentMap.entrySet().stream().filter(entry -> entry.getValue() > 1)
                .map(entry -> entry.getKey()).collect(Collectors.toList());

        System.out.println(duplicates);
    }
}
