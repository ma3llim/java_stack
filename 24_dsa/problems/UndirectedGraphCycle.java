package problems;

import java.util.ArrayList;
import java.util.Arrays;

public class UndirectedGraphCycle {
    public static boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];

        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                if (dfs(i, -1, adj, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean dfs(int node, int parent, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[node] = true;

        for (int neight : adj.get(node)) {
            if (!visited[neight]) {

                if (dfs(neight, node, adj, visited)) {
                    return true;
                }
            } else if (neight != parent) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println(isCycle(new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 2)),
                new ArrayList<>(Arrays.asList(0, 2)),
                new ArrayList<>(Arrays.asList(0, 1, 3)),
                new ArrayList<>(Arrays.asList(2))))));

        System.out.println(isCycle(new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1)),
                new ArrayList<>(Arrays.asList(0, 2)),
                new ArrayList<>(Arrays.asList(1, 3)),
                new ArrayList<>(Arrays.asList(2))))));
    }
}
