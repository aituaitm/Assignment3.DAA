package com.akbota;

import com.akbota.algorithms.KruskalAlgorithm;
import com.akbota.algorithms.PrimAlgorithm;
import com.akbota.graph.Edge;
import com.akbota.graph.Graph;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PerformanceConsistencyTest {

    @Test
    public void testExecutionTimeNonNegative() {
        List<String> nodes = Arrays.asList("A","B","C","D");
        List<Edge> edges = Arrays.asList(
                new Edge("A","B",1), new Edge("B","C",2),
                new Edge("C","D",3), new Edge("D","A",4)
        );
        Graph g = new Graph(nodes, edges);

        var prim = PrimAlgorithm.run(g);
        var kruskal = KruskalAlgorithm.run(g);

        assertTrue(prim.stats.elapsedMs() >= 0, "Prim time should be non-negative");
        assertTrue(kruskal.stats.elapsedMs() >= 0, "Kruskal time should be non-negative");
    }

    @Test
    public void testOperationCountsNonNegative() {
        List<String> nodes = Arrays.asList("A","B","C");
        List<Edge> edges = Arrays.asList(
                new Edge("A","B",1), new Edge("B","C",2)
        );
        Graph g = new Graph(nodes, edges);

        var prim = PrimAlgorithm.run(g);
        var kruskal = KruskalAlgorithm.run(g);

        assertTrue(prim.stats.totalOps() >= 0);
        assertTrue(kruskal.stats.totalOps() >= 0);
        assertTrue(prim.stats.comparisons >= 0);
        assertTrue(kruskal.stats.comparisons >= 0);
    }

    @Test
    public void testResultsReproducible() {
        List<String> nodes = Arrays.asList("A","B","C","D");
        List<Edge> edges = Arrays.asList(
                new Edge("A","B",2), new Edge("B","C",3),
                new Edge("C","D",1), new Edge("D","A",4),
                new Edge("A","C",5)
        );
        Graph g = new Graph(nodes, edges);

        var prim1 = PrimAlgorithm.run(g);
        var kruskal1 = KruskalAlgorithm.run(g);

        var prim2 = PrimAlgorithm.run(g);
        var kruskal2 = KruskalAlgorithm.run(g);

        assertEquals(prim1.totalCost, prim2.totalCost);
        assertEquals(kruskal1.totalCost, kruskal2.totalCost);
        assertEquals(prim1.totalCost, kruskal1.totalCost);
    }
}