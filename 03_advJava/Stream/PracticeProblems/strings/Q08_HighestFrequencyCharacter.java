package PracticeProblems.Stringbasedproblems;

import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class Findthehighestfrequencycharacter {
    public static void main(String[] args) {
        String str = "helloggg";

        System.out.println(
                str.chars().mapToObj(ch -> (char) ch)
                        .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                        .entrySet().stream().max(Comparator.comparing(Map.Entry::getValue))

        );
    }
}
