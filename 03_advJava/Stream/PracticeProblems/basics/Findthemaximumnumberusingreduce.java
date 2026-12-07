package PracticeProblems.basics;

import java.util.Arrays;

public class Findthemaximumnumberusingreduce {
    public static void main(String[] args) {
        int[] arr = { 10, 25, 40, 55, 60, 30, 80 };
        System.out.println(Arrays.stream(arr).reduce(0, (a, b) -> a > b ? a : b));
    }
}
