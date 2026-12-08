package PracticeProblems.Arraybasedproblems;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Findduplicatenumbers {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 4, 5, 6 };

        System.out.println(
                Arrays.stream(arr)
                        .boxed()
                        .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                        .entrySet()
                        .stream()
                        .filter(n -> n.getValue() > 1)
                        .collect(Collectors.toList())

        );
    }
}
