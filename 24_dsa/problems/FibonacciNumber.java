package problems;

public class FibonacciNumber {
    public static int fibBruteForce(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        return fib(n - 1) + fib(n - 2);
    }

    public static int fibBetter(int n) {
        if (n <= 1) {
            return n;
        }

        int[] arr = new int[n + 1];
        arr[0] = 0;
        arr[1] = 1;

        for (int i = 2; i < arr.length; i++) {
            arr[i] = arr[i - 1] + arr[i - 2];
        }

        return arr[n];
    }

    public static int fib(int n) {
        if (n <= 1) {
            return n;
        }

        int i = 0;
        int j = 1;

        for (int k = 2; k <= n; k++) {
            int curr = i + j;

            i = j;
            j = curr;
        }

        return j;
    }

    public static int fibWithDP(int n) {
        int[] dp = new int[n + 1];

        return solve(n, dp);
    }

    public static int solve(int n, int[] dp) {
        if (n <= 1) {
            return n;
        }

        if (dp[n] != 0) {
            return dp[n];
        }

        dp[n] = solve(n - 1, dp) + solve(n - 2, dp);

        return dp[n];
    }

    public static int fibWithTab(int n) {
        int[] dp = new int[n + 1];

        return solveWithTab(n, dp);
    }

    // Tabulation
    public static int solveWithTab(int n, int[] dp) {
        if (n <= 1) {
            return n;
        }

        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    public static int fibWithSpaceOptimize(int n) {
        int prev1 = 0;
        int prev2 = 1;

        if (n <= 1) {
            return n;
        }

        for (int i = 2; i <= n; i++) {
            int current = prev1 + prev2;

            prev1 = prev2;
            prev2 = current;
        }

        return prev2;
    }

    public static void main(String[] args) {
        System.out.println(fibWithSpaceOptimize(2));
        System.out.println(fibWithSpaceOptimize(3));
        System.out.println(fibWithSpaceOptimize(4));
    }
}
