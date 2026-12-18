package PracticeProblems.strings;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Topic: String Problems
 * Q05. Find the first non-repeated character.
 */
public class Q05_FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String str = "swiss";

        // LinkedHashMap keeps insertion order, so "first" really means first in the String.
        // A plain groupingBy() uses HashMap and the order would be random.
        Character result = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println(result); // w
    }
}
