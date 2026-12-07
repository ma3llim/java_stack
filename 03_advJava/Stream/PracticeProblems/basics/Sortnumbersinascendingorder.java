package PracticeProblems.basics;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sortnumbersinascendingorder {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 7, 3, 8, 4, 6 };

        int[] ascendingArr = Arrays.stream(arr).boxed().sorted((a, b) -> a - b).mapToInt(x -> x).toArray();
        List<Integer> asIntegers = Arrays.stream(arr).boxed().sorted((a, b) -> a - b).collect(Collectors.toList());
        System.out.println(Arrays.toString(ascendingArr));
        System.out.println(asIntegers);
    }
}
