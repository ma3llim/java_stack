package problems;

import java.util.Arrays;

public class AssignCookies {
    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int child = 0;
        int cookie = 0;

        while (child < g.length && cookie < s.length) {
            if (s[cookie] >= g[child]) {
                child++;
                cookie++;
            } else {
                cookie++;
            }
        }

        return child;
    }

    public static void main(String[] args) {
        System.out.println(findContentChildren(new int[] { 1, 2, 3 }, new int[] { 1, 1 }));
        System.out.println(findContentChildren(new int[] { 1, 2 }, new int[] { 1, 2, 3 }));
    }
}
