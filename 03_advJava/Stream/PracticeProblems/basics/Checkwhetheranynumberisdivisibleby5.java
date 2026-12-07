package PracticeProblems.basics;

import java.util.Arrays;

public class Checkwhetheranynumberisdivisibleby5 {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        System.out.println(Arrays.stream(arr).anyMatch(x -> x % 5 == 0));
    }
}
