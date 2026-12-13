package problems;

public class Knapsack {
    public static int knapsack(int W, int[] val, int[] wt) {
        int n = wt.length;

        return solve(n - 1, W, wt, val);
    }

    public static int solve(int i, int W, int[] wt, int[] val) {
        if (i < 0) {
            return 0;
        }

        // notPick
        int notPick = solve(i - 1, W, wt, val);

        // pick
        int pick = 0;

        if (wt[i] <= W) {
            pick = val[i] + solve(i - 1, W - wt[i], wt, val);
        }

        return Math.max(pick, notPick);
    }

    public static void main(String[] args) {
        System.out.println(knapsack(4, new int[] { 1, 2, 3 }, new int[] { 4, 5, 1 }));
        System.out.println(knapsack(3, new int[] { 1, 2, 3 }, new int[] { 4, 5, 6 }));
        System.out.println(knapsack(5, new int[] { 10, 40, 30, 50 }, new int[] { 5, 4, 2, 3 }));
    }
}
