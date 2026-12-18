package PracticeProblems.basics;

import java.util.Arrays;

public class Findthefirstthreeelements {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50, 60 };
        int[] obj = Arrays.stream(arr).limit(3).toArray();

        System.out.println(Arrays.toString(obj));
    }
}
