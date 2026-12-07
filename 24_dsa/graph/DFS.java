package graph;

import java.util.ArrayList;
import java.util.Arrays;

public class DFS {
    public static ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[adj.size()];

        dfsTraversal(0, adj, visited, result);

        return result;
    }

    private static void dfsTraversal(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited,
            ArrayList<Integer> result) {

        visited[node] = true;
        result.add(node);

        for (int neigh : adj.get(node)) {
            if (!visited[neigh]) {
                dfsTraversal(neigh, adj, visited, result);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(dfs(new ArrayList<>(Arrays.asList(new ArrayList<>(Arrays.asList(2, 3, 1)),
                new ArrayList<>(Arrays.asList(0)), new ArrayList<>(Arrays.asList(0, 4)),
                new ArrayList<>(Arrays.asList(0)), new ArrayList<>(Arrays.asList(2))))));
    }
}
