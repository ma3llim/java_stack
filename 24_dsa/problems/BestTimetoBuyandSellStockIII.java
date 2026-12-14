package problems;

import java.util.Arrays;

public class BestTimetoBuyandSellStockIII {
    public static int maxProfit(int[] prices) {
        return solve(prices, 0, 4, prices.length);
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

    public static int maxProfitWithDp(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][5];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solveWithDP(prices, 0, n, 4, dp);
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
        System.out.println(maxProfit(new int[] { 3, 3, 5, 0, 0, 3, 1, 4 }));
        System.out.println(maxProfit(new int[] { 1, 2, 3, 4, 5 }));
        System.out.println(maxProfit(new int[] { 7, 6, 4, 3, 1 }));
    }
}
