package com.akbota;

import com.akbota.algorithms.KruskalAlgorithm;
import com.akbota.algorithms.PrimAlgorithm;
import com.akbota.graph.Edge;
import com.akbota.graph.Graph;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class PrimKruskalTest {

    private Graph sample() {
        List<String> nodes = Arrays.asList("A","B","C","D","E");
        List<Edge> edges = Arrays.asList(
                new Edge("A","B",4),
                new Edge("A","C",3),
                new Edge("B","C",2),
                new Edge("B","D",5),
                new Edge("C","D",7),
                new Edge("C","E",8),
                new Edge("D","E",6)
        );
        return new Graph(nodes, edges);
    }

    @Test
    public void testMSTCostEquality() {
        Graph g = sample();
        var p = PrimAlgorithm.run(g);
        var k = KruskalAlgorithm.run(g);
        Assertions.assertEquals(p.totalCost, k.totalCost);
        Assertions.assertEquals(g.verticesCount() - 1, p.mstEdges.size());
        Assertions.assertEquals(g.verticesCount() - 1, k.mstEdges.size());
    }
}
