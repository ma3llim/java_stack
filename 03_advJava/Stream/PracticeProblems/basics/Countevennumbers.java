package PracticeProblems.basics;

import java.util.Arrays;

public class Countevennumbers {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        System.out.println(Arrays.stream(arr).filter(x -> x % 2 == 0).count());
    }
}
