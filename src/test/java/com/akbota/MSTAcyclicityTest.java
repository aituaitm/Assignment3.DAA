package com.akbota;

import com.akbota.algorithms.KruskalAlgorithm;
import com.akbota.algorithms.PrimAlgorithm;
import com.akbota.graph.Edge;
import com.akbota.graph.Graph;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MSTAcyclicityTest {

    @Test
    public void testMSTIsAcyclic() {
        List<String> nodes = Arrays.asList("A","B","C","D","E");
        List<Edge> edges = Arrays.asList(
                new Edge("A","B",1), new Edge("B","C",2),
                new Edge("C","D",3), new Edge("D","E",4),
                new Edge("A","E",5), new Edge("B","E",6)
        );
        Graph g = new Graph(nodes, edges);

        var prim = PrimAlgorithm.run(g);
        var kruskal = KruskalAlgorithm.run(g);

        assertEquals(nodes.size() - 1, prim.mstEdges.size());
        assertEquals(nodes.size() - 1, kruskal.mstEdges.size());
    }
}