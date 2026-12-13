package problems;

import java.util.Arrays;

public class Knapsack {
    public static int knapsackBruteForce(int W, int[] val, int[] wt) {
        int n = wt.length;

        return solveBruteForce(n - 1, W, wt, val);
    }

    public static int solveBruteForce(int i, int W, int[] wt, int[] val) {
        if (i < 0) {
            return 0;
        }

        // notPick
        int notPick = solveBruteForce(i - 1, W, wt, val);

        // pick
        int pick = 0;

        if (wt[i] <= W) {
            pick = val[i] + solveBruteForce(i - 1, W - wt[i], wt, val);
        }

        return Math.max(pick, notPick);
    }

    public static int knapsack(int W, int[] val, int[] wt) {
        int n = wt.length;
        int[][] dp = new int[n][W + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(n - 1, W, wt, val, dp);
    }

    public static int solve(int i, int W, int[] wt, int[] val, int[][] dp) {
        if (i < 0) {
            return 0;
        }

        if (dp[i][W] != -1) {
            return dp[i][W];
        }

        // notPick
        int notPick = solve(i - 1, W, wt, val, dp);

        // pick
        int pick = 0;

        if (wt[i] <= W) {
            pick = val[i] + solve(i - 1, W - wt[i], wt, val, dp);
        }

        dp[i][W] = Math.max(pick, notPick);

        return dp[i][W];
    }

    public static int knapsackWithTabulation(int W, int[] val, int[] wt) {
        int n = wt.length;
        int[] dp = new int[W + 1];

        for (int i = 0; i < n; i++) {
            for (int cap = W; cap >= wt[i]; cap--) {
                dp[cap] = Math.max(dp[cap], val[i] + dp[cap - wt[i]]);
            }
        }

        return dp[W];
    }

    public static void main(String[] args) {
        System.out.println(knapsackWithTabulation(4, new int[] { 1, 2, 3 }, new int[] { 4, 5, 1 }));
        System.out.println(knapsackWithTabulation(3, new int[] { 1, 2, 3 }, new int[] { 4, 5, 6 }));
        System.out.println(knapsackWithTabulation(5, new int[] { 10, 40, 30, 50 }, new int[] { 5, 4, 2, 3 }));
    }
}
