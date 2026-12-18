package PracticeProblems.Stringbasedproblems;

import java.util.stream.Collectors;

public class Sortcharactersalphabetically {
    public static void main(String[] args) {
        String str = "hello";

        System.out.println(str.chars()
                .sorted()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining()));
    }
}
