package PracticeProblems.strings;

import java.util.stream.Collectors;

/**
 * Topic: String Problems
 * Q09. Sort characters alphabetically.
 */
public class Q09_SortCharactersAlphabetically {
    public static void main(String[] args) {
        String str = "hello";

        System.out.println(str.chars()
                .sorted()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining()));
    }
}
