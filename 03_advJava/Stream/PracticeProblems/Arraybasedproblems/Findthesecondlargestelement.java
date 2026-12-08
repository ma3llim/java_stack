package PracticeProblems.Arraybasedproblems;

import java.util.Arrays;
import java.util.Comparator;

public class Findthesecondlargestelement {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 10, 4, 5, 6 };
        int secondLargestElment = Arrays.stream(arr).distinct().boxed().sorted(Comparator.reverseOrder()).skip(1)
                .findFirst().get();

        int secondSmallestElement = Arrays.stream(arr).distinct().boxed().sorted().skip(1).findFirst().get();

        System.out.println(secondLargestElment);
        System.out.println(secondSmallestElement);
    }
}
