package problems;

public class LongestCommonSubsequence {
    public static int longestCommonSubsequence(String text1, String text2) {
        return solve(text1.length() - 1, text2.length() - 1, text1, text2);
    }

    public static int solve(int i, int j, String text1, String text2) {
        if (i < 0 || j < 0) {
            return 0;
        }

        if (text1.charAt(i) == text2.charAt(j)) {
            return 1 + solve(i - 1, j, text1, text2);
        }

        return Math.max(solve(i - 1, j, text1, text2), solve(i, j - 1, text1, text2));
    }

    public static void main(String[] args) {
        System.out.println(longestCommonSubsequence("abcde", "ace"));
        System.out.println(longestCommonSubsequence("abc", "abc"));
        System.out.println(longestCommonSubsequence("abc", "def"));

    }
}
