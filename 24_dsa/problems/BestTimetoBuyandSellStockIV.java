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

    public static void main(String[] args) {
        System.out.println(maxProfit(2, new int[] { 2, 4, 1 }));
        System.out.println(maxProfit(2, new int[] { 3, 2, 6, 5, 0, 3 }));
    }
}
