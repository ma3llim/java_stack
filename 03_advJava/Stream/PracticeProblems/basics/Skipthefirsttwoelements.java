package PracticeProblems.basics;

import java.util.Arrays;

public class Skipthefirsttwoelements {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50, 60 };
        int[] obj = Arrays.stream(arr).skip(2).toArray();

        System.out.println(Arrays.toString(obj));
    }
}
