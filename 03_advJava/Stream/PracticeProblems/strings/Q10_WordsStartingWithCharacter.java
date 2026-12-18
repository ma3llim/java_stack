package PracticeProblems.strings;

import java.util.Arrays;
import java.util.List;

/**
 * Topic: String Problems
 * Q10. Find words starting with a particular character.
 */
public class Q10_WordsStartingWithCharacter {
    public static void main(String[] args) {
        String str = "apple banana avocado mango apricot";
        char ch = 'a';

        // filter() instead of forEach + list.add(): no side effects, the stream builds the result
        List<String> result = Arrays.stream(str.split("\\s+"))
                .filter(word -> word.startsWith(String.valueOf(ch)))
                .toList();

        System.out.println(result); // [apple, avocado, apricot]
    }
}
