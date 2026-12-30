package problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EncodeandDecodeStrings {
    public static String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();

        for (String str : strs) {
            result.append(str.length())
                    .append('#')
                    .append(str);
        }

        return result.toString();
    }

    public static List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int delimiter = i;

            while (str.charAt(delimiter) != '#') {
                delimiter++;
            }

            int length = Integer.parseInt(str.substring(i, delimiter));

            int start = delimiter + 1;
            int end = start + length;

            result.add(str.substring(start, end));

            i = end;
        }

        return result;
    }

    public static void main(String[] args) {
        String str1 = encode(Arrays.asList("Hello", "World", "Java"));
        System.out.println(str1);
        System.out.println(decode(str1));
    }
}
