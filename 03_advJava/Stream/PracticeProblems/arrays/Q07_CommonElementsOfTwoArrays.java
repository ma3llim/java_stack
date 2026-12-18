package PracticeProblems.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Topic: Array and Number Problems
 * Q07. Find common elements between two arrays.
 */
public class Q07_CommonElementsOfTwoArrays {
    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 4, 5 };
        int[] arr2 = { 3, 4, 5, 6, 7 };

        Set<Integer> secondSet = Arrays.stream(arr2).boxed().collect(Collectors.toSet());

        List<Integer> commonList = Arrays.stream(arr1)
                .boxed()
                .distinct()
                .filter(n -> secondSet.contains(n))
                .collect(Collectors.toList());

        System.out.println(commonList);
    }
}
