package com.akbota.algorithms;

import com.akbota.graph.Edge;
import com.akbota.graph.Graph;
import com.akbota.mst.UnionFind;
import com.akbota.util.Stats;

import java.util.*;

public class KruskalAlgorithm {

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

        Map<String,Integer> idx = g.indexMap();
        int n = g.verticesCount();
        List<Edge> edges = new ArrayList<>(g.edges);

        edges.sort((a,b) -> {
            stats.comparisons++;
            return Integer.compare(a.weight, b.weight);
        });

        UnionFind uf = new UnionFind(n, stats);
        List<Edge> mst = new ArrayList<>();
        int total = 0;
        for (Edge e : edges) {
            int u = idx.get(e.from);
            int v = idx.get(e.to);
            if (uf.union(u, v)) {
                mst.add(e);
                total += e.weight;
                if (mst.size() == n - 1) break;
            }
        }

        stats.stopTimer();
        return new Result(mst, total, stats);
    }
}
