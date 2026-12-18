package PracticeProblems.strings;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Topic: String Problems
 * Q06. Find the first repeated character.
 */
public class Q06_FirstRepeatedCharacter {
    public static void main(String[] args) {
        String str = "programming";

        // Approach 1: first character (in String order) whose count is > 1
        Character firstWithDuplicate = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println(firstWithDuplicate); // r

        // Approach 2: first character that is SEEN AGAIN while scanning (Set.add returns false)
        Set<Character> seen = new HashSet<>();
        Character firstSeenAgain = str.chars().mapToObj(c -> (char) c)
                .filter(c -> !seen.add(c))
                .findFirst()
                .orElse(null);
        System.out.println(firstSeenAgain); // r
    }
}
