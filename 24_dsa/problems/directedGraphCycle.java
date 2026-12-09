package problems;

import java.util.ArrayList;
import java.util.Arrays;

public class directedGraphCycle {
    public static boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];
        boolean[] pathVisited = new boolean[v];

        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                if (dfs(i, adj, visited, pathVisited)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] pathVisited) {
        visited[node] = true;
        pathVisited[node] = true;

        for (int neight : adj.get(node)) {
            if (!visited[neight]) {
                if (dfs(neight, adj, visited, pathVisited)) {
                    return true;
                }
            } else if (pathVisited[neight]) {
                return true;
            }
        }

        pathVisited[node] = false;

        return false;
    }

    public static void main(String[] args) {
        System.out.println(isCyclic(new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1)),
                new ArrayList<>(Arrays.asList(2)),
                new ArrayList<>(Arrays.asList(0, 3)),
                new ArrayList<>(Arrays.asList())))));

        System.out.println(isCyclic(new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 2)),
                new ArrayList<>(Arrays.asList(2)),
                new ArrayList<>(Arrays.asList(3)),
                new ArrayList<>(Arrays.asList())))));
    }
}
