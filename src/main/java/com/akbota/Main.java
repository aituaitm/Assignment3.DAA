package com.akbota;

import com.akbota.algorithms.KruskalAlgorithm;
import com.akbota.algorithms.PrimAlgorithm;
import com.akbota.analysis.PerformanceAnalyzer;
import com.akbota.generator.DatasetGenerator;
import com.akbota.graph.Graph;
import com.akbota.graph.GraphVisualizer;
import com.akbota.io.CSVWriter;
import com.akbota.io.JSONReader;
import com.akbota.io.JSONWriter;
import com.akbota.model.MSTResult;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        File datasetsDir = new File("datasets");
        if (!datasetsDir.exists()) datasetsDir.mkdirs();
        File outputDir = new File("output");
        if (!outputDir.exists()) outputDir.mkdirs();
        File chartsDir = new File("output/charts");
        if (!chartsDir.exists()) chartsDir.mkdirs();

        String inputPath = "datasets/ass_3_input_generated.json";
        File inputFile = new File(inputPath);

        if (!inputFile.exists()) {
            System.out.println("Input not found — generating dataset (this may take a while for large graphs)...");
            DatasetGenerator.generate(inputPath, 12345L);
            System.out.println("Generated " + inputPath);
        }

        System.out.println("Reading input graphs...");
        List<Graph> graphs = JSONReader.readGraphs(inputFile);
        List<MSTResult> results = new ArrayList<>();

        int gid = 1;
        for (Graph g : graphs) {
            System.out.println("Processing graph " + gid + " (V=" + g.verticesCount() + ", E=" + g.edgesCount() + ")");

            String pngPath = "output/graph_" + gid + ".png";
            GraphVisualizer.saveGraphImage(g, pngPath, null);

            PrimAlgorithm.Result p = PrimAlgorithm.run(g);
            KruskalAlgorithm.Result k = KruskalAlgorithm.run(g);

            String pngMstPath = "output/graph_" + gid + "_mst.png";
            GraphVisualizer.saveGraphImage(g, pngMstPath, p.mstEdges);

            MSTResult mr = new MSTResult(gid, g.verticesCount(), g.edgesCount(),
                    p.mstEdges, p.totalCost, p.stats,
                    k.mstEdges, k.totalCost, k.stats);
            results.add(mr);
            gid++;
        }

        File outJson = new File("output/ass_3_output_example.json");
        JSONWriter.writeResults(outJson, results);
        System.out.println("Saved full results JSON to: " + outJson.getAbsolutePath());

        File outCsv = new File("output/ass_3_results_summary.csv");
        CSVWriter.writeSummary(outCsv, results);
        System.out.println("Saved CSV summary to: " + outCsv.getAbsolutePath());

        System.out.println("Generating performance analysis charts...");
        PerformanceAnalyzer.generateAllCharts(results, "output/charts");

        System.out.println("Done. All outputs are in the 'output' folder.");
        System.out.println("Charts are saved in: output/charts/");

        System.out.println("\n=== PERFORMANCE SUMMARY ===");
        for (MSTResult result : results) {
            if (result.getVertexCount() > 500) {
                double primTime = result.getPrimStats().elapsedMs();
                double kruskalTime = result.getKruskalStats().elapsedMs();
                double ratio = kruskalTime / primTime;

                System.out.printf("Graph %2d (V=%4d): Prim=%.3fms, Kruskal=%.3fms, Ratio=%.3f%n",
                        result.getGraphId(), result.getVertexCount(), primTime, kruskalTime, ratio);
            }
        }
    }
}