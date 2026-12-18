package PracticeProblems.basics;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Findnumbersgreaterthanten {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 10, 12, 15, 4, 8, 45, 78, 12, 50, 56, 44 };

        List<Integer> tenGreater1 = Arrays.stream(arr).filter(x -> x > 10).boxed().collect(Collectors.toList());
        System.out.println(tenGreater1);

        int[] tenGreater2 = Arrays.stream(arr).filter(x -> x > 10).toArray();
        System.out.println(tenGreater2.toString());
    }
}
