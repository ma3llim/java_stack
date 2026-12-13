package problems;

import java.util.Arrays;

public class HouseRobber {
    public static int robBruteForce(int[] nums) {
        return solveBruteForce(nums.length - 1, nums);
    }

    public static int solveBruteForce(int i, int[] nums) {
        if (i < 0) {
            return 0;
        }

        if (i == 0) {
            return nums[0];
        }

        int rob = nums[i] + solveBruteForce(i - 2, nums);
        int skip = solveBruteForce(i - 1, nums);

        return Math.max(rob, skip);
    }

    public static int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return solve(n - 1, nums, dp);
    }

    public static int solve(int i, int[] nums, int[] dp) {
        if (i < 0) {
            return 0;
        }

        if (i == 0) {
            return nums[0];
        }
        if (dp[i] != -1) {
            return dp[i];
        }

        int rob = nums[i] + solve(i - 2, nums, dp);
        int skip = solve(i - 1, nums, dp);
        dp[i] = Math.max(rob, skip);

        return dp[i];
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[] { 1, 2, 3, 1 }));
        System.out.println(rob(new int[] { 2, 7, 9, 3, 1 }));
    }
}
