package problems;

import blocks.TreeNode;

public class SumRoottoLeafNumbers {
    public static int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    public static int dfs(TreeNode root, int sum) {
        if (root == null) {
            return 0;
        }

        sum = sum * 10 + root.val;

        if (root.left == null && root.right == null) {
            return sum;
        }

        return dfs(root.left, sum) + dfs(root.right, sum);
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(1);
        input1.left = new TreeNode(2);
        input1.right = new TreeNode(3);
        System.out.println(sumNumbers(input1));

        TreeNode input2 = new TreeNode(4);
        input2.left = new TreeNode(9);
        input2.right = new TreeNode(0);
        input2.left.left = new TreeNode(5);
        input2.left.right = new TreeNode(1);
        System.out.println(sumNumbers(input2));
    }
}
