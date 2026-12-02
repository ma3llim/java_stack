package problems;

import blocks.TreeNode;

public class SymmetricTree {
    public static boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }

        return isMirron(root.left, root.right);
    }

    public static boolean isMirron(TreeNode left, TreeNode right) {
        if (left == null && right == null) {
            return true;
        }

        if (left == null || right == null) {
            return false;
        }

        return left.val == right.val && isMirron(left.left, right.right) && isMirron(left.right, right.left);
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(1);
        input1.left = new TreeNode(2);
        input1.left.left = new TreeNode(3);
        input1.left.right = new TreeNode(4);
        input1.right = new TreeNode(2);
        input1.right.left = new TreeNode(4);
        input1.right.right = new TreeNode(3);
        System.out.println(isSymmetric(input1));

        TreeNode input2 = new TreeNode(1);
        input2.left = new TreeNode(2);
        input2.left.right = new TreeNode(3);
        input2.right = new TreeNode(2);
        input2.right.right = new TreeNode(3);
        System.out.println(isSymmetric(input2));
    }
}
