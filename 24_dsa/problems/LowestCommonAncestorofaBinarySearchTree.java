package problems;

import blocks.TreeNode;

public class LowestCommonAncestorofaBinarySearchTree {
    public static TreeNode lowestCommonAncestorBruteForce(TreeNode root, TreeNode p, TreeNode q) {
        if (p.val < root.val && q.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }
        if (p.val > root.val && q.val > root.val) {
            return lowestCommonAncestor(root.right, p, q);
        }

        return root;
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        while (root != null) {
            if (p.val < root.val && q.val < root.val) {
                root = root.left;
            } else if (p.val > root.val && q.val > root.val) {
                root = root.right;
            } else {
                return root;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(6);
        input1.left = new TreeNode(2);
        input1.right = new TreeNode(8);
        input1.left.left = new TreeNode(0);
        input1.left.right = new TreeNode(4);
        input1.right.left = new TreeNode(7);
        input1.right.right = new TreeNode(9);
        input1.left.right.left = new TreeNode(3);
        input1.left.right.right = new TreeNode(5);
        TreeNode p1 = input1.left;
        TreeNode q1 = input1.right;
        System.out.println(lowestCommonAncestor(input1, p1, q1).val);

        TreeNode input2 = new TreeNode(6);
        input2.left = new TreeNode(2);
        input2.right = new TreeNode(8);
        input2.left.left = new TreeNode(0);
        input2.left.right = new TreeNode(4);
        input2.right.left = new TreeNode(7);
        input2.right.right = new TreeNode(9);
        input2.left.right.left = new TreeNode(3);
        input2.left.right.right = new TreeNode(5);
        TreeNode p2 = input2.left;
        TreeNode q2 = input2.left.right;
        System.out.println(lowestCommonAncestor(input2, p2, q2).val);

        TreeNode input3 = new TreeNode(2);
        input3.left = new TreeNode(1);
        TreeNode p3 = input3;
        TreeNode q3 = input3.left;
        System.out.println(lowestCommonAncestor(input3, p3, q3).val);
    }
}
