package PracticeProblems.basics;

import java.util.Arrays;

public class Findthefirstnumbergreaterthanfifty {
    public static void main(String[] args) {
        int[] arr = { 10, 25, 40, 55, 60, 30, 80 };
        System.out.println(Arrays.stream(arr).filter(x -> x > 50).findFirst().orElse(0));
    }
}
