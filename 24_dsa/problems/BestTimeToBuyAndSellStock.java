package problems;

public class BestTimeToBuyAndSellStock {
    public static int maxProfitBruteForce(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i];

                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }
        return maxProfit;
    }

    public static int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            int profit = prices[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
            }

        }
        return maxProfit;
    }

    public static int maxProfitRec(int[] prices) {
        return solve(prices, 0, prices.length - 1, 2);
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
            int sell = solve(price, i + 1, n, k - 1) + price[i];
            int skip = solve(price, i + 1, n, k);

            return Math.max(skip, sell);
        }
    }

    public static void main(String[] args) {
        System.out.println(maxProfitRec(new int[] { 7, 1, 5, 3, 6, 4 }));
        System.out.println(maxProfitRec(new int[] { 7, 6, 4, 3, 1 }));
    }
}
