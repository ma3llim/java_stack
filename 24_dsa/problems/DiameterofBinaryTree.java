package problems;

import blocks.TreeNode;

public class DiameterofBinaryTree {
    static int diameter;

    public static int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        height(root);
        return diameter;
    }

    private static int height(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = height(root.left);
        int right = height(root.right);

        diameter = Math.max(diameter, left + right);

        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(1);
        input1.left = new TreeNode(2);
        input1.right = new TreeNode(3);
        input1.left.left = new TreeNode(4);
        input1.left.right = new TreeNode(5);
        System.out.println(diameterOfBinaryTree(input1));

        TreeNode input2 = new TreeNode(1);
        input2.left = new TreeNode(2);
        System.out.println(diameterOfBinaryTree(input2));
    }
}
