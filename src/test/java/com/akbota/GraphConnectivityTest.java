package com.akbota;

import com.akbota.algorithms.KruskalAlgorithm;
import com.akbota.algorithms.PrimAlgorithm;
import com.akbota.graph.Edge;
import com.akbota.graph.Graph;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class GraphConnectivityTest {
    @Test
    public void testDisconnectedGraph() {
        List<String> nodes = Arrays.asList("A","B","C");
        List<Edge> edges = Arrays.asList(new Edge("A","B",1));
        Graph g = new Graph(nodes, edges);
        var p = PrimAlgorithm.run(g);
        var k = KruskalAlgorithm.run(g);
        Assertions.assertTrue(p.mstEdges.size() < g.verticesCount()-1 || k.mstEdges.size() < g.verticesCount()-1);
    }
}
