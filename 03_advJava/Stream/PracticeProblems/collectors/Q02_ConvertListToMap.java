package PracticeProblems.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Topic: Collectors
 * Q02. Convert List into Map.
 */
public class Q02_ConvertListToMap {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 2, 3, 4, 5, 5, 6);

        // toMap(keyMapper, valueMapper, mergeFunction)
        // The merge function is REQUIRED when keys can repeat,
        // otherwise toMap() throws IllegalStateException (Duplicate key).
        Map<Integer, Integer> countMap = list.stream().collect(
                Collectors.toMap(n -> n, n -> 1, (oldValue, newValue) -> oldValue + newValue));
        System.out.println(countMap); // {1=1, 2=2, 3=1, 4=1, 5=2, 6=1}

        // Common interview variant: word -> length
        List<String> words = Arrays.asList("java", "stream", "map");
        Map<String, Integer> lengthMap = words.stream()
                .collect(Collectors.toMap(w -> w, String::length));
        System.out.println(lengthMap); // {java=4, stream=6, map=3} (order not guaranteed)
    }
}
