package PracticeProblems.fundamentals;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Topic: Stream Fundamentals (intermediate operations)
 * Q12. Find unique words from a list.
 */
public class Q12_FindUniqueWords {
    public static void main(String[] args) {
        List<String> words = List.of("java", "python", "java", "c++", "python", "go", "java");
        List<String> uniqueWords = words.stream().distinct().collect(Collectors.toList());
        System.out.println(uniqueWords);
    }
}
