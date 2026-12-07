package PracticeProblems.basics;

import java.util.Arrays;

public class Sortnumbersindescendingorder {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 7, 3, 8, 4, 6 };

        int[] desOrder = Arrays.stream(arr).boxed().sorted((a, b) -> b - a).mapToInt(x -> x).toArray();
        System.out.println(Arrays.toString(desOrder));
    }
}
