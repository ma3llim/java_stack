package PracticeProblems.Collectors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Groupwordsbasedontheirlength {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(Arrays.asList("apple", "bat", "cat", "mango", "dog", "banana", "kiwi"));
        System.out.println(words.stream().collect(Collectors.groupingBy(word -> word.length())));
    }
}
