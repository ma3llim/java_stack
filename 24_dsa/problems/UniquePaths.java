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

    public static int uniquePathsWithDP(int m, int n) {
        int[][] dp = new int[m][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solveWithDp(m - 1, n - 1, dp);
    }

    public static int solveWithDp(int i, int j, int[][] dp) {
        if (i == 0 || j == 0) {
            return 1;
        }

        if (i < 0 || j < 0) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int up = solve(i - 1, j);
        int left = solve(i, j - 1);

        return dp[i][j] = up + left;
    }

    public static int uniquePathsWithTabulation(int m, int n) {
        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) {
                    dp[i][j] = 1;
                    continue;
                }

                int up = 0;
                int left = 0;

                if (i > 0) {
                    up = dp[i - 1][j];
                }

                if (j > 0) {
                    left = dp[i][j - 1];
                }

                dp[i][j] = up + left;
            }
        }

        return dp[m - 1][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(uniquePathsWithTabulation(3, 7));
        System.out.println(uniquePathsWithTabulation(3, 2));
    }
}
