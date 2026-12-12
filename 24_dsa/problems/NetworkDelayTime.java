package problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class NetworkDelayTime {
    public static int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new int[] { v, w });
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        dist[k] = 0;
        pq.add(new int[] { 0, k });

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int time = current[0];
            int node = current[1];

            if (time > dist[node]) {
                continue;
            }

            for (int[] neigh : adj.get(node)) {
                int nextNode = neigh[0];
                int wieght = neigh[1];
                int newTime = time + wieght;

                if (newTime < dist[nextNode]) {
                    dist[nextNode] = newTime;
                    pq.add(new int[] { newTime, nextNode });
                }

            }
        }

        int answer = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            answer = Math.max(answer, dist[i]);
        }

        return answer;
    }

    public static void main(String[] args) {
        System.out.println(networkDelayTime(new int[][] { { 2, 1, 1 }, { 2, 3, 1 }, { 3, 4, 1 } }, 4, 2));
        System.out.println(networkDelayTime(new int[][] { { 1, 2, 1 } }, 2, 1));
        System.out.println(networkDelayTime(new int[][] { { 1, 2, 1 } }, 2, 2));
    }
}
