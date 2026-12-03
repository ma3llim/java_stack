package problems;

import blocks.TreeNode;

public class PathSum {
    public static boolean hasPathSumBruteForce(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }

        targetSum -= root.val;

        if (root.left == null && root.right == null) {
            return targetSum == 0;
        }

        return hasPathSumBruteForce(root.left, targetSum) || hasPathSumBruteForce(root.right, targetSum);
    }

    public static boolean hasPathSum(TreeNode root, int targetSum) {
        int sum = 0;
        return dfs(root, targetSum, sum);
    }

    public static boolean dfs(TreeNode root, int targetSum, int sum) {
        if (root == null) {
            return false;
        }

        sum += root.val;

        if (root.left == null && root.right == null) {
            return sum == targetSum;
        }

        return dfs(root.left, targetSum, sum) || dfs(root.right, targetSum, sum);
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(5);
        input1.left = new TreeNode(4);
        input1.right = new TreeNode(8);
        input1.left.left = new TreeNode(11);
        input1.right.left = new TreeNode(13);
        input1.right.right = new TreeNode(4);
        input1.left.left.left = new TreeNode(7);
        input1.left.left.right = new TreeNode(2);
        input1.right.right.right = new TreeNode(1);
        int targetSum1 = 22;
        System.out.println(hasPathSum(input1, targetSum1));

        TreeNode input2 = new TreeNode(1);
        input2.left = new TreeNode(2);
        input2.right = new TreeNode(3);
        int targetSum2 = 5;
        System.out.println(hasPathSum(input2, targetSum2));

        TreeNode input3 = null;
        int targetSum3 = 0;
        System.out.println(hasPathSum(input3, targetSum3));
    }
}
