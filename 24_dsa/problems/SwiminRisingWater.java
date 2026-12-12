package problems;

import java.util.Arrays;
import java.util.PriorityQueue;

public class SwiminRisingWater {
    public static int swimInWater(int[][] grid) {
        int n = grid.length;

        int[][] dist = new int[n][n];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int[][] dirs = {
                { -1, 0 }, // Up
                { 1, 0 }, // Down
                { 0, -1 }, // Left
                { 0, 1 } // Right
        };

        dist[0][0] = grid[0][0];
        pq.add(new int[] { grid[0][0], 0, 0 });

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int time = current[0];
            int r = current[1];
            int c = current[2];

            if (r == n - 1 && c == n - 1) {
                return time;
            }

            if (time > dist[r][c]) {
                continue;
            }

            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr < 0 || nc < 0 || nr >= n || nc >= n) {
                    continue;
                }

                int newTime = Math.max(time, grid[nr][nc]);

                if (newTime < dist[nr][nc]) {
                    dist[nr][nc] = newTime;

                    pq.add(new int[] { newTime, nr, nc });
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        System.out.println(swimInWater(new int[][] { { 0, 2 }, { 1, 3 } }));
        System.out.println(swimInWater(new int[][] { { 0, 1, 2, 3, 4 }, { 24, 23, 22, 21, 5 }, { 12, 13, 14, 15, 16 },
                { 11, 17, 18, 19, 20 }, { 10, 9, 8, 7, 6 } }));
    }
}
