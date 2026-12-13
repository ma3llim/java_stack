package problems;

public class HouseRobber {
    public static int rob(int[] nums) {
        return solve(nums.length - 1, nums);
    }

    public static int solve(int i, int[] nums) {
        if (i < 0) {
            return 0;
        }

        if (i == 0) {
            return nums[0];
        }

        int rob = nums[i] + solve(i - 2, nums);
        int skip = solve(i - 1, nums);

        return Math.max(rob, skip);
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[] { 1, 2, 3, 1 }));
        System.out.println(rob(new int[] { 2, 7, 9, 3, 1 }));
    }
}
