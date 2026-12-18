package PracticeProblems.collectors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Topic: Collectors
 * Q09. Group words based on their length.
 */
public class Q09_GroupWordsByLength {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(Arrays.asList("apple", "bat", "cat", "mango", "dog", "banana", "kiwi"));
        System.out.println(words.stream().collect(Collectors.groupingBy(word -> word.length())));
    }
}
