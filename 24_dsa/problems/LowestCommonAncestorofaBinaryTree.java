package problems;

import blocks.TreeNode;

public class LowestCommonAncestorofaBinaryTree {
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || p == root || q == root) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) {
            return root;
        }

        return left != null ? left : right;
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(3);
        input1.left = new TreeNode(5);
        input1.right = new TreeNode(1);
        input1.left.left = new TreeNode(6);
        input1.left.right = new TreeNode(2);
        input1.right.left = new TreeNode(0);
        input1.right.right = new TreeNode(8);
        input1.left.right.left = new TreeNode(7);
        input1.left.right.right = new TreeNode(4);
        TreeNode p1 = input1.left; // 5
        TreeNode q1 = input1.right; // 1
        System.out.println(lowestCommonAncestor(input1, p1, q1).val);

        TreeNode input2 = new TreeNode(3);
        input2.left = new TreeNode(5);
        input2.right = new TreeNode(1);
        input2.left.left = new TreeNode(6);
        input2.left.right = new TreeNode(2);
        input2.right.left = new TreeNode(0);
        input2.right.right = new TreeNode(8);
        input2.left.right.left = new TreeNode(7);
        input2.left.right.right = new TreeNode(4);
        TreeNode p2 = input2.left; // 5
        TreeNode q2 = input2.left.right.right; // 4
        System.out.println(lowestCommonAncestor(input2, p2, q2).val); // 5

        TreeNode input3 = new TreeNode(1);
        input3.left = new TreeNode(2);
        TreeNode p3 = input3; // 1
        TreeNode q3 = input3.left; // 2
        System.out.println(lowestCommonAncestor(input3, p3, q3).val); // 1
    }
}
