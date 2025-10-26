package com.akbota.analysis;

import com.akbota.model.MSTResult;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import java.awt.*;
import java.io.File;
import java.util.List;

public class OperationsAnalyzer {

    public static void generateOperationsCharts(List<MSTResult> results, String outputDir) {
        DefaultCategoryDataset primOpsDataset = new DefaultCategoryDataset();
        DefaultCategoryDataset kruskalOpsDataset = new DefaultCategoryDataset();

        for (MSTResult result : results) {
            String category = getGraphCategory(result.getVertexCount());
            long primOps = result.getPrimStats().totalOps();
            long kruskalOps = result.getKruskalStats().totalOps();

            primOpsDataset.addValue(primOps, "Prim Operations", category);
            kruskalOpsDataset.addValue(kruskalOps, "Kruskal Operations", category);
        }

        JFreeChart primOpsChart = ChartFactory.createBarChart(
                "Prim's Algorithm - Operations by Category",
                "Graph Category",
                "Number of Operations",
                primOpsDataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        JFreeChart kruskalOpsChart = ChartFactory.createBarChart(
                "Kruskal's Algorithm - Operations by Category",
                "Graph Category",
                "Number of Operations",
                kruskalOpsDataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        saveChart(primOpsChart, outputDir + "/prim_operations.png", 800, 600);
        saveChart(kruskalOpsChart, outputDir + "/kruskal_operations.png", 800, 600);
    }

    private static String getGraphCategory(int vertexCount) {
        if (vertexCount <= 50) return "Small (n≤50)";
        else if (vertexCount <= 300) return "Medium (n≤300)";
        else if (vertexCount <= 1000) return "Large (n≤1000)";
        else return "Extra Large (n>1000)";
    }

    private static void saveChart(JFreeChart chart, String filePath, int width, int height) {
        try {
            ChartUtils.saveChartAsPNG(new File(filePath), chart, width, height);
            System.out.println("Saved operations chart: " + filePath);
        } catch (Exception e) {
            System.err.println("Error saving operations chart: " + e.getMessage());
        }
    }
}