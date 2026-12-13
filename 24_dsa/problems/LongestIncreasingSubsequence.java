package problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LongestIncreasingSubsequence {
    public static int lengthOfLIS(int[] nums) {
        return solve(0, -1, nums);
    }

    public static int solve(int index, int prevIndex, int[] nums) {
        if (index == nums.length) {
            return 0;
        }

        // Not Pick
        int notPick = solve(index + 1, prevIndex, nums);

        // Pick
        int pick = 0;

        if (prevIndex == -1 || nums[index] > nums[prevIndex]) {
            pick = 1 + solve(index + 1, index, nums);
        }

        return Math.max(pick, notPick);
    }

    public static int lengthOfLISDP(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solveDP(0, -1, nums, dp);
    }

    public static int solveDP(int index, int prevIndex, int[] nums, int[][] dp) {
        if (index == nums.length) {
            return 0;
        }

        if (dp[index][prevIndex + 1] != -1) {
            return dp[index][prevIndex + 1];
        }

        // Not Pick
        int notPick = solveDP(index + 1, prevIndex, nums, dp);

        // Pick
        int pick = 0;
        if (prevIndex == -1 || nums[index] > nums[prevIndex]) {
            pick = 1 + solveDP(index + 1, index, nums, dp);
        }

        return dp[index][prevIndex + 1] = Math.max(pick, notPick);
    }

    public static int lengthOfLISTabulation(int[] nums) {
        int n = nums.length;

        int[] result = new int[n];
        Arrays.fill(result, 1);

        int answer = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    result[i] = Math.max(result[i], result[j] + 1);
                }
            }

            answer = Math.max(answer, result[i]);
        }

        return answer;
    }

    public static int lengthOfLISBinarySearch(int[] nums) {
        List<Integer> tails = new ArrayList<>();

        for (int num : nums) {
            int left = 0;
            int right = tails.size();

            while (left < right) {
                int middle = left + (right - left) / 2;

                if (tails.get(middle) < num) {
                    left = middle + 1;
                } else {
                    right = middle;
                }
            }

            if (left == tails.size()) {
                tails.add(num);
            } else {
                tails.set(left, num);
            }
        }

        return tails.size();
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLISTabulation(new int[] { 10, 9, 2, 5, 3, 7, 101, 18 }));
        System.out.println(lengthOfLISTabulation(new int[] { 0, 1, 0, 3, 2, 3 }));
        System.out.println(lengthOfLISTabulation(new int[] { 7, 7, 7, 7, 7, 7, 7 }));
    }
}
