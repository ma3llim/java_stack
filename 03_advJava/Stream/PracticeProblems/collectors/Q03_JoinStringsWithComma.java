package PracticeProblems.Collectors;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertListofStringsintoacommaseparatedString {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "mango");
        String result = list.stream().collect(Collectors.joining(", "));

        System.out.println(result);
    }
}
