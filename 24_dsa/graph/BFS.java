package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class BFS {
    public static ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> result = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[adj.size()];

        queue.add(0);
        visited[0] = true;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            result.add(node);

            for (int neigh : adj.get(node)) {
                if (!visited[neigh]) {
                    visited[neigh] = true;
                    queue.add(neigh);
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(bfs(new ArrayList<>(Arrays.asList(new ArrayList<>(Arrays.asList(2, 3, 1)),
                new ArrayList<>(Arrays.asList(0)), new ArrayList<>(Arrays.asList(0, 4)),
                new ArrayList<>(Arrays.asList(0)), new ArrayList<>(Arrays.asList(2))))));
    }
}
