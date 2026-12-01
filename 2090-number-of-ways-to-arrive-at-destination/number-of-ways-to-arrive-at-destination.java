import java.util.*;

class Solution {
    public int countPaths(int n, int[][] roads) {
        List<List<long[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] road : roads) {
            graph.get(road[0]).add(new long[]{road[1], road[2]});
            graph.get(road[1]).add(new long[]{road[0], road[2]});
        }

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        int[] ways = new int[n];
        dist[0] = 0;
        ways[0] = 1;

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        pq.offer(new long[]{0, 0});

        int mod = 1000000007;

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();

            int node = (int) curr[0];
            long d = curr[1];

            if (d > dist[node]) continue;

            for (long[] next : graph.get(node)) {
                int neighbor = (int) next[0];
                long newDist = d + next[1];

                if (newDist < dist[neighbor]) {
                    dist[neighbor] = newDist;
                    ways[neighbor] = ways[node];
                    pq.offer(new long[]{neighbor, newDist});
                } 
                else if (newDist == dist[neighbor]) {
                    ways[neighbor] = (ways[neighbor] + ways[node]) % mod;
                }
            }
        }

        return ways[n - 1];
    }
}