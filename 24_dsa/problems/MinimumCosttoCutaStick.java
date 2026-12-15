package problems;

import java.util.Arrays;

public class MinimumCosttoCutaStick {
    public static int minCost(int n, int[] cuts) {
        Arrays.sort(cuts);
        int m = cuts.length;
        int[] arr = new int[m + 2];

        arr[0] = 0;
        arr[m + 1] = n;

        for (int i = 0; i < m; i++) {
            arr[i + 1] = cuts[i];
        }

        return solve(1, m, arr);
    }

    public static int solve(int i, int j, int[] cuts) {
        if (i > j) {
            return 0;
        }

        int minCost = Integer.MAX_VALUE;

        for (int k = i; k <= j; k++) {
            int cost = cuts[j + 1] - cuts[i - 1] + solve(i, k - 1, cuts) + solve(k + 1, j, cuts);

            minCost = Math.min(minCost, cost);
        }

        return minCost;
    }

    public static void main(String[] args) {
        System.out.println(minCost(7, new int[] { 1, 3, 4, 5 }));
        System.out.println(minCost(9, new int[] { 5, 6, 1, 4, 2 }));
    }
}
