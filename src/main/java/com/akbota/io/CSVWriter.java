package com.akbota.io;

import com.akbota.model.MSTResult;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

public class CSVWriter {
    public static void writeSummary(File file, List<MSTResult> results) {
        try (PrintWriter w = new PrintWriter(new FileWriter(file))) {
            w.println("graph_id,vertices,edges,density,prim_total_cost,prim_time_ms,prim_operations,prim_comparisons,prim_pq_ops," +
                    "kruskal_total_cost,kruskal_time_ms,kruskal_operations,kruskal_comparisons,kruskal_unions,kruskal_finds," +
                    "graph_category");

            for (MSTResult r : results) {
                double density = calculateDensity(r.getVertexCount(), r.getEdgeCount());
                String category = getGraphCategory(r.getVertexCount());

                w.printf("%d,%d,%d,%.4f,%d,%.3f,%d,%d,%d,%d,%.3f,%d,%d,%d,%d,%s%n",
                        r.getGraphId(),
                        r.getVertexCount(),
                        r.getEdgeCount(),
                        density,
                        r.getPrimTotalCost(),
                        r.getPrimStats().elapsedMs(),
                        r.getPrimStats().totalOps(),
                        r.getPrimStats().comparisons,
                        r.getPrimStats().pqOps,
                        r.getKruskalTotalCost(),
                        r.getKruskalStats().elapsedMs(),
                        r.getKruskalStats().totalOps(),
                        r.getKruskalStats().comparisons,
                        r.getKruskalStats().unions,
                        r.getKruskalStats().finds,
                        category
                );
            }
        } catch (Exception ex) {
            System.err.println("Error writing CSV: " + ex.getMessage());
        }
    }

    private static double calculateDensity(int vertices, int edges) {
        long maxEdges = (long) vertices * (vertices - 1) / 2;
        return maxEdges > 0 ? (double) edges / maxEdges : 0;
    }

    private static String getGraphCategory(int vertexCount) {
        if (vertexCount <= 50) return "Small";
        else if (vertexCount <= 300) return "Medium";
        else if (vertexCount <= 1000) return "Large";
        else return "Extra Large";
    }
}