package problems;

import blocks.TreeNode;

public class RecoverBinarySearchTree {
    TreeNode prev = null;
    TreeNode first = null;
    TreeNode second = null;

    public void recoverTree(TreeNode root) {
        prev = null;
        first = null;
        second = null;

        inorder(root);

        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    private void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);

        if (prev != null && prev.val > root.val) {
            if (first == null) {
                first = prev;
            }

            second = root;
        }

        prev = root;

        inorder(root.right);
    }

    public static void main(String[] args) {
        RecoverBinarySearchTree obj = new RecoverBinarySearchTree();

        TreeNode input1 = new TreeNode(1);
        input1.left = new TreeNode(3);
        input1.left.right = new TreeNode(2);
        obj.recoverTree(input1);
        System.out.println(input1);

        TreeNode input2 = new TreeNode(3);
        input2.left = new TreeNode(1);
        input2.right = new TreeNode(4);
        input2.right.left = new TreeNode(2);
        obj.recoverTree(input2);
        System.out.println(input2);
    }
}
