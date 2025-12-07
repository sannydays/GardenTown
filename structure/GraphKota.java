package structure;

import java.util.*;

public class GraphKota {
    private Map<Integer, List<Edge>> adjList = new HashMap<>();

    public void addEdge(int from, int to, int weight) {
        adjList.computeIfAbsent(from, k -> new ArrayList<>()).add(new Edge(to, weight));
        adjList.computeIfAbsent(to, k -> new ArrayList<>()).add(new Edge(from, weight)); // bidirectional
    }

    public List<Edge> getTetangga(int node) {
        return adjList.getOrDefault(node, new ArrayList<>());
    }

    public static class Edge {
        public int target;
        public int weight;

        public Edge(int target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }
}
