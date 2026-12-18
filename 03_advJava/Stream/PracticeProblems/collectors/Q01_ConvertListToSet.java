package PracticeProblems.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Topic: Collectors
 * Q01. Convert List into Set.
 */
public class Q01_ConvertListToSet {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 2, 3, 4, 5, 5, 6);

        Set<Integer> set = list.stream().collect(Collectors.toSet());

        System.out.println(set); // [1, 2, 3, 4, 5, 6]
    }
}
