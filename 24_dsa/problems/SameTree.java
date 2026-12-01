package problems;

import blocks.TreeNode;

public class SameTree {
    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    public static void main(String[] args) {
        TreeNode input1p = new TreeNode(1);
        input1p.left = new TreeNode(2);
        input1p.right = new TreeNode(3);
        TreeNode input1q = new TreeNode(1);
        input1q.left = new TreeNode(2);
        input1q.right = new TreeNode(3);
        System.out.println(isSameTree(input1p, input1q));

        TreeNode input2p = new TreeNode(1);
        input2p.left = new TreeNode(2);
        TreeNode input2q = new TreeNode(1);
        input2q.right = new TreeNode(2);
        System.out.println(isSameTree(input2p, input2q));

        TreeNode input3p = new TreeNode(1);
        input3p.left = new TreeNode(2);
        input3p.right = new TreeNode(1);
        TreeNode input3q = new TreeNode(1);
        input3q.left = new TreeNode(1);
        input3q.right = new TreeNode(2);
        System.out.println(isSameTree(input3p, input3q));
    }
}
