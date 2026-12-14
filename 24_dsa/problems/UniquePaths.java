package problems;

import java.util.Arrays;

public class UniquePaths {
    public static int uniquePaths(int m, int n) {
        return solve(m - 1, n - 1);
    }

    public static int solve(int i, int j) {
        if (i == 0 || j == 0) {
            return 1;
        }

        if (i < 0 || j < 0) {
            return 0;
        }

        int up = solve(i - 1, j);
        int left = solve(i, j - 1);

        return up + left;
    }

    public static void main(String[] args) {
        System.out.println(uniquePaths(3, 7));
        System.out.println(uniquePaths(3, 2));
    }
}
