package problems;

public class ClimbingStairs {
    public static int climbStairsBruteForce(int n) {
        if (n <= 2) {
            return n;
        }

        return climbStairsBruteForce(n - 1) + climbStairsBruteForce(n - 2);
    }

    public static int climbStairs(int n) {
        int[] dp = new int[n + 1];

        return solve(n, dp);
    }

    public static int solve(int n, int[] dp) {
        if (n <= 2) {
            return n;
        }

        if (dp[n] != 0) {
            return dp[n];
        }

        dp[n] = solve(n - 1, dp) + solve(n - 2, dp);

        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(2));
        System.out.println(climbStairs(3));
    }
}
