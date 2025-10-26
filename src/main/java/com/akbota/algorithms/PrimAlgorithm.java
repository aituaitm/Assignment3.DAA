package com.akbota.algorithms;

import com.akbota.graph.Edge;
import com.akbota.graph.Graph;
import com.akbota.util.Stats;

import java.util.*;

public class PrimAlgorithm {

    public static class Result {
        public final List<Edge> mstEdges;
        public final int totalCost;
        public final Stats stats;
        public Result(List<Edge> mstEdges, int totalCost, Stats stats) {
            this.mstEdges = mstEdges;
            this.totalCost = totalCost;
            this.stats = stats;
        }
    }

    public static Result run(Graph g) {
        Stats stats = new Stats();
        stats.startTimer();

        List<String> nodes = g.nodes;
        int n = nodes.size();
        Map<String,Integer> idx = g.indexMap();
        Map<String, List<Edge>> adj = g.adjacencyMap();

        boolean[] used = new boolean[n];
        int[] minEdge = new int[n];
        String[] from = new String[n];
        Arrays.fill(minEdge, Integer.MAX_VALUE);

        minEdge[0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.add(new int[]{0,0});
        stats.pqOps++;

        List<Edge> mst = new ArrayList<>();
        int total = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            stats.pqOps++;
            int cost = cur[0];
            int v = cur[1];
            if (used[v]) continue;
            used[v] = true;
            if (from[v] != null) {
                mst.add(new Edge(from[v], nodes.get(v), cost));
                total += cost;
            }
            String vName = nodes.get(v);
            for (Edge e : adj.get(vName)) {
                int to = idx.get(e.to);
                stats.comparisons++;
                if (!used[to] && e.weight < minEdge[to]) {
                    minEdge[to] = e.weight;
                    from[to] = vName;
                    pq.add(new int[]{e.weight, to});
                    stats.pqOps++;
                }
            }
        }

        stats.stopTimer();
        return new Result(mst, total, stats);
    }
}
