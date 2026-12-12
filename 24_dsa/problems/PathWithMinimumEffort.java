package problems;

import java.util.Arrays;
import java.util.PriorityQueue;

public class PathWithMinimumEffort {
    public static int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        int[][] dist = new int[m][n];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int[][] dirs = {
                { -1, 0 },
                { 1, 0 },
                { 0, -1 },
                { 0, 1 }
        };

        dist[0][0] = 0;
        pq.add(new int[] { 0, 0, 0 });

        while (!pq.isEmpty()) {
            int[] current = pq.poll();

            int effort = current[0];
            int r = current[1];
            int c = current[2];

            if (effort > dist[r][c]) {
                continue;
            }

            if (r == m - 1 && c == n - 1) {
                return effort;
            }

            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr < 0 || nc < 0 || nr >= m || nc >= n) {
                    continue;
                }

                int difference = Math.abs(heights[r][c] - heights[nr][nc]);

                int newEffort = Math.max(effort, difference);

                if (newEffort < dist[nr][nc]) {
                    dist[nr][nc] = newEffort;

                    pq.add(new int[] { newEffort, nr, nc });
                }
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        System.out.println(minimumEffortPath(new int[][] { { 1, 2, 2 }, { 3, 8, 2 }, { 5, 3, 5 } }));
        System.out.println(minimumEffortPath(new int[][] { { 1, 2, 3 }, { 3, 8, 4 }, { 5, 3, 5 } }));
        System.out.println(minimumEffortPath(new int[][] { { 1, 2, 1, 1, 1 }, { 1, 2, 1, 2, 1 }, { 1, 2, 1, 2, 1 },
                { 1, 2, 1, 2, 1 }, { 1, 1, 1, 2, 1 } }));
    }
}