package PracticeProblems.Arraybasedproblems;

import java.util.Arrays;

public class Findthelargestelement {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };

        System.out.println(Arrays.stream(arr).max().getAsInt());
    }
}
