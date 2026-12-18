package PracticeProblems.Stringbasedproblems;

import java.util.stream.Collectors;

public class Findthefirstrepeatedcharacter {
    public static void main(String[] args) {
        String str = "hello";

        System.out.println(
                str.chars().mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                        .entrySet()
                        .stream()
                        .filter(n -> n.getValue() > 1).findFirst()

        );
    }
}
