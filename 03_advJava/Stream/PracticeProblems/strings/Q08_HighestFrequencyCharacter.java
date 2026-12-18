package PracticeProblems.strings;

import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Topic: String Problems
 * Q08. Find the highest-frequency character.
 */
public class Q08_HighestFrequencyCharacter {
    public static void main(String[] args) {
        String str = "helloggg";

        System.out.println(
                str.chars().mapToObj(ch -> (char) ch)
                        .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                        .entrySet().stream().max(Comparator.comparing(Map.Entry::getValue))

        );
    }
}
