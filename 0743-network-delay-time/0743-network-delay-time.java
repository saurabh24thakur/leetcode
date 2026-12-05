import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] time : times) {
            int u = time[0];
            int v = time[1];
            int w = time[2];

            ArrayList<Integer> edge = new ArrayList<>();
            edge.add(v);
            edge.add(w);

            adj.get(u).add(edge);
        }

        ArrayList<Integer> dist = solve(adj, k);

        int max = 0;

        for (int i = 1; i <= n; i++) {
            if (dist.get(i) == Integer.MAX_VALUE) {
                return -1;
            }
            max = Math.max(max, dist.get(i));
        }

        return max;
    }

    static class Pair {
        int node;
        int dis;

        Pair(int node, int dis) {
            this.node = node;
            this.dis = dis;
        }
    }

    public static ArrayList<Integer> solve(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src
    ) {
        int n = adj.size();

        int[] cost = new int[n];

        PriorityQueue<Pair> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.dis, b.dis)
        );

        Arrays.fill(cost, Integer.MAX_VALUE);

        cost[src] = 0;
        minHeap.add(new Pair(src, 0));

        while (!minHeap.isEmpty()) {
            Pair curr = minHeap.poll();

            int node = curr.node;
            int dis = curr.dis;

            if (dis > cost[node]) {
                continue;
            }

            for (ArrayList<Integer> arr : adj.get(node)) {
                int neighbour = arr.get(0);
                int weight = arr.get(1);

                if (dis + weight < cost[neighbour]) {
                    cost[neighbour] = dis + weight;
                    minHeap.add(new Pair(neighbour, cost[neighbour]));
                }
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int distance : cost) {
            result.add(distance);
        }

        return result;
    }
}