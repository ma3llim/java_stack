package PracticeProblems.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Topic: Collectors
 * Q03. Convert List of Strings into a comma-separated String.
 */
public class Q03_JoinStringsWithComma {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "mango");
        String result = list.stream().collect(Collectors.joining(", "));

        System.out.println(result);
    }
}
