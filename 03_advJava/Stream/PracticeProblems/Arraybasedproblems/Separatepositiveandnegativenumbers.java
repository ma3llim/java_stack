package PracticeProblems.Arraybasedproblems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Separatepositiveandnegativenumbers {
    public static void main(String[] args) {
        int[] arr = { 10, -5, 20, -15, 0, -2, 30 };

        Map<Boolean, List<Integer>> result = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.partitioningBy(n -> n >= 0));

        System.out.println("Positive: " + result.get(true));
        System.out.println("Negative: " + result.get(false));
    }
}
