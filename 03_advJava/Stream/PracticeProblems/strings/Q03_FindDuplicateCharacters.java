package PracticeProblems.strings;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Topic: String Problems
 * Q03. Find duplicate characters.
 */
public class Q03_FindDuplicateCharacters {
    public static void main(String[] args) {
        String str = "hello";

        List<Character> duplicates = str.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println(duplicates);
    }
}
