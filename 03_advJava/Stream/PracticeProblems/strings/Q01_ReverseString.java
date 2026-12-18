package PracticeProblems.Stringbasedproblems;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseaStringusingStream {
    public static void main(String[] args) {
        String str = "hello";

        String reverseString = IntStream.range(0, str.length())
                .mapToObj(i -> str.charAt(str.length() - 1 - i))
                .map(String::valueOf).collect(Collectors.joining());

        System.out.println(reverseString);
    }
}
