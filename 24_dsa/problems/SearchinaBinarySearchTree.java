package problems;

import blocks.TreeNode;

public class SearchinaBinarySearchTree {
    public static TreeNode searchBSTBruteForce(TreeNode root, int val) {
        if (root == null || root.val == val) {
            return root;
        }

        if (val < root.val) {
            return searchBST(root.left, val);
        }

        return searchBST(root.right, val);
    }

    public static TreeNode searchBST(TreeNode root, int val) {
        while (root != null) {
            if (root.val == val) {
                return root;
            } else if (val < root.val) {
                root = root.left;
            } else if (val > root.val) {
                root = root.right;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(4);
        input1.left = new TreeNode(2);
        input1.right = new TreeNode(7);
        input1.left.left = new TreeNode(1);
        input1.left.right = new TreeNode(3);
        int val1 = 2;
        System.out.println(searchBST(input1, val1));

        TreeNode input2 = new TreeNode(4);
        input2.left = new TreeNode(2);
        input2.right = new TreeNode(7);
        input2.left.left = new TreeNode(1);
        input2.left.right = new TreeNode(3);
        int val2 = 5;
        System.out.println(searchBST(input2, val2));
    }
}
