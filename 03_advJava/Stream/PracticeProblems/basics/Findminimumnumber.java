package PracticeProblems.basics;

import java.util.Arrays;

public class Findminimumnumber {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 4, 5, 6, 1 };
        int min = Arrays.stream(arr).min().getAsInt();

        System.out.println(min);
    }
}
