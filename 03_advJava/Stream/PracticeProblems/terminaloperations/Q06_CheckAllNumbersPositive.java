package PracticeProblems.basics;

import java.util.Arrays;

public class Checkwhetherallnumbersarepositive {
    public static void main(String[] args) {
        int[] arr = { 2, 4, 6 };

        System.out.println(Arrays.stream(arr).allMatch(x -> x % 2 == 0));
    }
}
