package problems;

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

    public static void main(String[] args) {
        System.out.println(lengthOfLIS(new int[] { 10, 9, 2, 5, 3, 7, 101, 18 }));
        System.out.println(lengthOfLIS(new int[] { 0, 1, 0, 3, 2, 3 }));
        System.out.println(lengthOfLIS(new int[] { 7, 7, 7, 7, 7, 7, 7 }));
    }
}
