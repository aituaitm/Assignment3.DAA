package com.akbota.model;

import com.akbota.graph.Edge;
import com.akbota.util.Stats;

import java.util.List;

public class MSTResult {
    private final int graphId;
    private final int vertexCount;
    private final int edgeCount;

    private final List<Edge> primMstEdges;
    private final int primTotalCost;
    private final Stats primStats;

    private final List<Edge> kruskalMstEdges;
    private final int kruskalTotalCost;
    private final Stats kruskalStats;

    public MSTResult(int graphId, int vertexCount, int edgeCount,
                     List<Edge> primMstEdges, int primTotalCost, Stats primStats,
                     List<Edge> kruskalMstEdges, int kruskalTotalCost, Stats kruskalStats) {
        this.graphId = graphId;
        this.vertexCount = vertexCount;
        this.edgeCount = edgeCount;
        this.primMstEdges = primMstEdges;
        this.primTotalCost = primTotalCost;
        this.primStats = primStats;
        this.kruskalMstEdges = kruskalMstEdges;
        this.kruskalTotalCost = kruskalTotalCost;
        this.kruskalStats = kruskalStats;
    }

    public int getGraphId() { return graphId; }
    public int getVertexCount() { return vertexCount; }
    public int getEdgeCount() { return edgeCount; }

    public List<Edge> getPrimMstEdges() { return primMstEdges; }
    public int getPrimTotalCost() { return primTotalCost; }
    public Stats getPrimStats() { return primStats; }

    public List<Edge> getKruskalMstEdges() { return kruskalMstEdges; }
    public int getKruskalTotalCost() { return kruskalTotalCost; }
    public Stats getKruskalStats() { return kruskalStats; }
}
