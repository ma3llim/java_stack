package PracticeProblems.strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Topic: String Problems
 * Q04. Find unique characters.
 */
public class Q04_FindUniqueCharacters {
    public static void main(String[] args) {
        String str = "hhello";
        List<Character> unique = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());

        System.out.println(Arrays.toString(unique.toArray()));
    }
}
