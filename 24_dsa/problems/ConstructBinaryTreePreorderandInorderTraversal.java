package problems;

import java.util.HashMap;
import java.util.Map;

import blocks.TreeNode;

public class ConstructBinaryTreePreorderandInorderTraversal {
    int preorderIndex = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        preorderIndex = 0;

        return build(preorder, 0, inorder.length - 1, map);
    }

    private TreeNode build(int[] preorder, int left, int right, Map<Integer, Integer> map) {
        if (left > right) {
            return null;
        }

        int rootValue = preorder[preorderIndex++];
        TreeNode root = new TreeNode(rootValue);

        int mid = map.get(rootValue);

        root.left = build(preorder, left, mid - 1, map);
        root.right = build(preorder, mid + 1, right, map);

        return root;
    }

    public static void main(String[] args) {
        ConstructBinaryTreePreorderandInorderTraversal obj = new ConstructBinaryTreePreorderandInorderTraversal();

        System.out.println(obj.buildTree(new int[] { 3, 9, 20, 15, 7 }, new int[] { 9, 3, 15, 20, 7 }));
        System.out.println(obj.buildTree(new int[] { -1 }, new int[] { -1 }));
    }
}
