package PracticeProblems.basics;

import java.util.Arrays;

public class Findthefirstelement {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };

        int num = Arrays.stream(arr).findFirst().orElse(-1);

        System.out.println(num);
    }
}
