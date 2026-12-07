package PracticeProblems.basics;

import java.util.Arrays;

public class Findthesumofsquaresofevennumbers {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50, 60 };

        int sum = Arrays.stream(arr).filter(x -> x % 2 == 0).map(x -> x * x).reduce(0, (a, b) -> a + b);
        System.out.println(sum);
    }
}
