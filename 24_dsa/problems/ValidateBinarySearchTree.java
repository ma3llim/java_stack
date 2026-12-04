package problems;

import blocks.TreeNode;

public class ValidateBinarySearchTree {
    TreeNode prev = null;

    public boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }

        if (!isValidBST(root.left)) {
            return false;
        }

        if (prev != null && root.val <= prev.val) {
            return false;
        }
        prev = root;

        return isValidBST(root.right);
    }

    public static void main(String[] args) {
        ValidateBinarySearchTree obj = new ValidateBinarySearchTree();

        TreeNode input1 = new TreeNode(2);
        input1.left = new TreeNode(1);
        input1.right = new TreeNode(3);
        System.out.println(obj.isValidBST(input1));

        TreeNode input2 = new TreeNode(5);
        input2.left = new TreeNode(1);
        input2.right = new TreeNode(4);
        input2.right.left = new TreeNode(3);
        input2.right.right = new TreeNode(6);
        System.out.println(obj.isValidBST(input2));
    }
}
