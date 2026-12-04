package problems;

import java.util.LinkedList;
import java.util.Queue;

import blocks.TreeNode;

public class CheckCompletenessofaBinaryTree {
    public static boolean isCompleteTree(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        boolean end = false;

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            if (node == null) {
                end = true;
            } else {
                if (end) {
                    return false;
                }

                queue.add(node.left);
                queue.add(node.right);
            }
        }
        return true;
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(1);
        input1.left = new TreeNode(2);
        input1.right = new TreeNode(3);
        input1.left.left = new TreeNode(4);
        input1.left.right = new TreeNode(5);
        input1.right.left = new TreeNode(6);
        System.out.println(isCompleteTree(input1));

        TreeNode input2 = new TreeNode(1);
        input2.left = new TreeNode(2);
        input2.right = new TreeNode(3);
        input2.left.left = new TreeNode(4);
        input2.left.right = new TreeNode(5);
        input2.right.right = new TreeNode(7);
        System.out.println(isCompleteTree(input2));
    }
}
