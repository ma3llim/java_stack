package PracticeProblems.basics;

import java.util.List;
import java.util.stream.Collectors;

public class Finduniquewordsfromalist {
    public static void main(String[] args) {
        List<String> words = List.of("java", "python", "java", "c++", "python", "go", "java");
        List<String> uniqueWords = words.stream().distinct().collect(Collectors.toList());
        System.out.println(uniqueWords);
    }
}
