package PracticeProblems.Stringbasedproblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Findwordsstartingwithaparticularcharacter {
    public static void main(String[] args) {
        String str = "apple banana avocado mango apricot";
        char ch = 'a';

        String[] strArr = str.split(" ");
        List<String> result = new ArrayList<>();

        Arrays.stream(strArr).forEach(str2 -> {
            if (str2.startsWith(String.valueOf(ch))) {
                result.add(str2);
            }
        });

        System.out.println(result);
    }
}
