package problems;

import java.util.Arrays;

public class IsGraphBipartite {
    public static boolean isBipartite(int[][] graph) {
        int v = graph.length;
        int[] colors = new int[v];
        Arrays.fill(colors, -1);

        for (int i = 0; i < v; i++) {
            if (colors[i] == -1) {
                if (!dfs(i, 0, graph, colors)) {
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean dfs(int node, int currentColor, int[][] graph, int[] colors) {
        colors[node] = currentColor;

        for (int neighbor : graph[node]) {
            if (colors[neighbor] == -1) {
                if (!dfs(neighbor, 1 - currentColor, graph, colors)) {
                    return false;
                }
            } else if (colors[neighbor] == currentColor) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isBipartite(new int[][] { { 1, 2, 3 }, { 0, 2 }, { 0, 1, 3 }, { 0, 2 } }));
        System.out.println(isBipartite(new int[][] { { 1, 3 }, { 0, 2 }, { 1, 3 }, { 0, 2 } }));
    }
}
