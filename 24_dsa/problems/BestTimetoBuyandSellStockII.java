package problems;

public class BestTimetoBuyandSellStockII {
    public static int maxProfit(int[] prices) {
        return solve(prices, 0, prices.length, 2);
    }

    public static int solve(int[] price, int i, int n, int k) {
        if (i == n || k == 0) {
            return 0;
        }

        if (k == 2) {
            int buy = solve(price, i + 1, n, k - 1) - price[i];
            int skip = solve(price, i + 1, n, k);

            return Math.max(skip, buy);
        } else {
            int sell = solve(price, i + 1, n, 2) + price[i];
            int skip = solve(price, i + 1, n, k);

            return Math.max(skip, sell);
        }
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[] { 7, 1, 5, 3, 6, 4 }));
        System.out.println(maxProfit(new int[] { 1, 2, 3, 4, 5 }));
        System.out.println(maxProfit(new int[] { 7, 6, 4, 3, 1 }));
    }
}
