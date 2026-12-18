package PracticeProblems.strings;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Topic: String Problems
 * Q07. Count the frequency of each character.
 */
public class Q07_CharacterFrequency {
    public static void main(String[] args) {
        String str = "banana";

        Map<Character, Long> frequency = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        System.out.println(frequency); // {b=1, a=3, n=2}
    }
}
