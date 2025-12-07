package structure;

import java.util.*;

public class Djikstra {
    private final GraphKota graph;

    public Djikstra(GraphKota graph) {
        this.graph = graph;
    }

    public Map<Integer, Integer> shortestPathFrom(int start) {
        Map<Integer, Integer> dist = new HashMap<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        pq.offer(new int[]{start, 0});
        dist.put(start, 0);

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int node = current[0];
            int currentDist = current[1];

            if (currentDist > dist.getOrDefault(node, Integer.MAX_VALUE)) continue;

            for (GraphKota.Edge edge : graph.getTetangga(node)) {
                int next = edge.target;
                int newDist = currentDist + edge.weight;

                if (newDist < dist.getOrDefault(next, Integer.MAX_VALUE)) {
                    dist.put(next, newDist);
                    pq.offer(new int[]{next, newDist});
                }
            }
        }

        return dist;
    }

    public int getDistance(int from, int to) {
        return shortestPathFrom(from).getOrDefault(to, Integer.MAX_VALUE);
    }
}
