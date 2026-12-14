package problems;

import java.util.Arrays;

public class BestTimetoBuyandSellStockIV {
    public static int maxProfit(int k, int[] prices) {
        return solve(prices, 0, k * k, prices.length);
    }

    public static int solve(int[] prices, int i, int k, int n) {
        if (i == n || k == 0) {
            return 0;
        }

        if (k % 2 == 0) {
            int buy = solve(prices, i + 1, k - 1, n) - prices[i];
            int skip = solve(prices, i + 1, k, n);

            return Math.max(skip, buy);
        } else {
            int sell = solve(prices, i + 1, k - 1, n) + prices[i];
            int skip = solve(prices, i + 1, k, n);

            return Math.max(skip, sell);
        }
    }

    public static int maxProfitWithDp(int k, int[] prices) {
        int n = prices.length;
        k = 2 * k;
        int[][] dp = new int[n][k + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solveWithDP(prices, 0, n, k, dp);
    }

    public static int solveWithDP(int[] prices, int i, int n, int k, int[][] dp) {
        if (i == n || k == 0) {
            return 0;
        }

        if (dp[i][k] != -1) {
            return dp[i][k];
        }

        if (k % 2 == 0) {
            int buy = solveWithDP(prices, i + 1, n, k - 1, dp) - prices[i];
            int skip = solveWithDP(prices, i + 1, n, k, dp);

            return dp[i][k] = Math.max(skip, buy);
        } else {
            int sell = solveWithDP(prices, i + 1, n, k - 1, dp) + prices[i];
            int skip = solveWithDP(prices, i + 1, n, k, dp);

            return dp[i][k] = Math.max(sell, skip);
        }
    }

    public static void main(String[] args) {
        System.out.println(maxProfitWithDp(2, new int[] { 2, 4, 1 }));
        System.out.println(maxProfitWithDp(2, new int[] { 3, 2, 6, 5, 0, 3 }));
    }
}
