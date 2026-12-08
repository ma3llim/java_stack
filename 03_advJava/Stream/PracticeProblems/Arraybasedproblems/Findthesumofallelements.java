package PracticeProblems.Arraybasedproblems;

import java.util.Arrays;

public class Findthesumofallelements {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 10, 4, 5, 6 };
        System.out.println(
                Arrays.stream(arr).reduce(0, (a, b) -> a + b));
    }
}
