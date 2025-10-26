package com.akbota.graph;

import java.util.*;

public class Graph {
    public final List<String> nodes;
    public final List<Edge> edges;

    public Graph(List<String> nodes, List<Edge> edges) {
        this.nodes = new ArrayList<>(nodes);
        this.edges = new ArrayList<>(edges);
    }

    public int verticesCount() { return nodes.size(); }
    public int edgesCount() { return edges.size(); }

    public Map<String, Integer> indexMap() {
        Map<String,Integer> m = new HashMap<>();
        for (int i = 0; i < nodes.size(); i++) m.put(nodes.get(i), i);
        return m;
    }

    public Map<String, List<Edge>> adjacencyMap() {
        Map<String, List<Edge>> map = new LinkedHashMap<>();
        for (String n : nodes) map.put(n, new ArrayList<>());
        for (Edge e : edges) {
            map.get(e.from).add(e);
            map.get(e.to).add(new Edge(e.to, e.from, e.weight));
        }
        return map;
    }
}
