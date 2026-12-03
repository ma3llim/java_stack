package problems;

import java.util.ArrayList;
import java.util.List;

import blocks.TreeNode;

public class PathSumII {
    public static List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();

        dfs(root, targetSum, 0, new ArrayList<>(), result);
        return result;
    }

    public static void dfs(TreeNode root, int targetSum, int sum, List<Integer> path, List<List<Integer>> result) {
        if (root == null) {
            return;
        }

        path.add(root.val);
        sum += root.val;

        if (root.left == null && root.right == null) {
            if (sum == targetSum) {
                result.add(new ArrayList<>(path));
            }
        } else {
            dfs(root.left, targetSum, sum, path, result);
            dfs(root.right, targetSum, sum, path, result);
        }

        path.remove(path.size() - 1);
    }

    public static void main(String[] args) {
        TreeNode input1 = new TreeNode(5);
        input1.left = new TreeNode(4);
        input1.right = new TreeNode(8);
        input1.left.left = new TreeNode(11);
        input1.right.left = new TreeNode(13);
        input1.right.right = new TreeNode(4);
        input1.left.left.left = new TreeNode(7);
        input1.left.left.right = new TreeNode(2);
        input1.right.right.left = new TreeNode(5);
        input1.right.right.right = new TreeNode(1);
        int targetSum1 = 22;
        System.out.println(pathSum(input1, targetSum1));

        TreeNode input2 = new TreeNode(1);
        input2.left = new TreeNode(2);
        input2.right = new TreeNode(3);
        int targetSum2 = 5;
        System.out.println(pathSum(input2, targetSum2));

        TreeNode input3 = new TreeNode(1);
        input3.left = new TreeNode(2);
        int targetSum3 = 0;
        System.out.println(pathSum(input3, targetSum3));
    }
}
