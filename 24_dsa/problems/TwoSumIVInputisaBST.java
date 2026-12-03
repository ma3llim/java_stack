package problems;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import blocks.TreeNode;

public class TwoSumIVInputisaBST {
    public static boolean findTargetBruteForce(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        inorder(root, k, list);

        int left = 0;
        int right = list.size() - 1;

        while (left < right) {
            int sum = list.get(left) + list.get(right);
            if (sum == k) {
                return true;
            } else if (sum > k) {
                right--;
            } else if (sum < k) {
                left++;
            }
        }

        return false;
    }

    public static void inorder(TreeNode root, int k, List<Integer> list) {
        if (root == null) {
            return;
        }

        inorder(root.left, k, list);
        list.add(root.val);
        inorder(root.right, k, list);
    }

    public static boolean findTarget(TreeNode root, int k) {
        Set<Integer> seen = new HashSet<>();

        return dfs(root, k, seen);
    }

    public static boolean dfs(TreeNode root, int k, Set<Integer> seen) {
        if (root == null) {
            return false;
        }

        int compliant = k - root.val;

        if (seen.contains(compliant)) {
            return true;
        }

        seen.add(root.val);

        return dfs(root.left, k, seen) || dfs(root.right, k, seen);
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(5);
        input1.left = new TreeNode(3);
        input1.right = new TreeNode(6);
        input1.left.left = new TreeNode(2);
        input1.left.right = new TreeNode(4);
        input1.right.right = new TreeNode(7);
        int k1 = 9;
        System.out.println(findTarget(input1, k1));

        TreeNode input2 = new TreeNode(5);
        input2.left = new TreeNode(3);
        input2.right = new TreeNode(6);
        input2.left.left = new TreeNode(2);
        input2.left.right = new TreeNode(4);
        input2.right.right = new TreeNode(7);
        int k2 = 28;
        System.out.println(findTarget(input2, k2));
    }
}
