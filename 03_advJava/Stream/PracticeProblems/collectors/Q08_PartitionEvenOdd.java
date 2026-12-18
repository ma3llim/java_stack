package PracticeProblems.collectors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Topic: Collectors
 * Q08. Partition numbers into even and odd.
 */
public class Q08_PartitionEvenOdd {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8));

        System.out.println(list.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0)));
    }
}
