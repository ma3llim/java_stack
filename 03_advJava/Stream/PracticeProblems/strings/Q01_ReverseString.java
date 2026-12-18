package PracticeProblems.strings;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Topic: String Problems
 * Q01. Reverse a String using Stream API.
 */
public class Q01_ReverseString {
    public static void main(String[] args) {
        String str = "hello";

        String reverseString = IntStream.range(0, str.length())
                .mapToObj(i -> str.charAt(str.length() - 1 - i))
                .map(String::valueOf).collect(Collectors.joining());

        System.out.println(reverseString);
    }
}
