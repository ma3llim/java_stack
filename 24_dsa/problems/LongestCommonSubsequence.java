package problems;

import java.util.Arrays;

public class LongestCommonSubsequence {
    public static int longestCommonSubsequence(String text1, String text2) {
        return solve(text1.length() - 1, text2.length() - 1, text1, text2);
    }

    public static int solve(int i, int j, String text1, String text2) {
        if (i < 0 || j < 0) {
            return 0;
        }

        if (text1.charAt(i) == text2.charAt(j)) {
            return 1 + solve(i - 1, j - 1, text1, text2);
        }

        return Math.max(solve(i - 1, j, text1, text2), solve(i, j - 1, text1, text2));
    }

    public static int longestCommonSubsequenceDP(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();

        int[][] dp = new int[n][m];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solveDP(n - 1, m - 1, text1, text2, dp);
    }

    public static int solveDP(int i, int j, String text1, String text2, int[][] dp) {
        if (i < 0 || j < 0) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        if (text1.charAt(i) == text2.charAt(j)) {
            return dp[i][j] = 1 + solveDP(i - 1, j - 1, text1, text2, dp);
        }

        int skipText1 = solveDP(i - 1, j, text1, text2, dp);
        int skipText2 = solveDP(i, j - 1, text1, text2, dp);

        return dp[i][j] = Math.max(skipText1, skipText2);
    }

    public static void main(String[] args) {
        System.out.println(longestCommonSubsequence("abcde", "ace"));
        System.out.println(longestCommonSubsequence("abc", "abc"));
        System.out.println(longestCommonSubsequence("abc", "def"));

    }
}
