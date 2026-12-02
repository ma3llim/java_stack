package problems;

import blocks.TreeNode;

public class InvertBinaryTree {
    public static TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);
        invertTree(root.right);

        return root;
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(4);
        input1.left = new TreeNode(2);
        input1.left.left = new TreeNode(1);
        input1.left.right = new TreeNode(3);
        input1.right = new TreeNode(7);
        input1.right.left = new TreeNode(6);
        input1.right.right = new TreeNode(9);
        System.out.println(invertTree(input1));

        TreeNode input2 = new TreeNode(2);
        input2.left = new TreeNode(1);
        input2.right = new TreeNode(3);
        System.out.println(invertTree(input2));
    }
}
