package PracticeProblems.basics;

import java.util.Arrays;

public class Calculatetheproduct {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        int product = Arrays.stream(arr).reduce(1, (a, b) -> a * b);
        System.out.println(product);
    }
}
