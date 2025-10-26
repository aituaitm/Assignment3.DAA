package com.akbota.analysis;

import com.akbota.model.MSTResult;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import java.awt.*;
import java.io.File;
import java.util.*;

public class PerformanceAnalyzer {

    public static void generateAllCharts(java.util.List<MSTResult> results, String outputDir) throws Exception {
        new File(outputDir).mkdirs();

        results.sort(Comparator.comparingInt(MSTResult::getVertexCount));

        generateSmoothTimeChart(results, outputDir + "/execution_time_analysis.png");
        generatePerformanceByCategoryChart(results, outputDir + "/performance_by_category.png");
        generateOperationsChart(results, outputDir + "/operations_comparison.png");
    }

    private static void generateSmoothTimeChart(java.util.List<MSTResult> results, String filePath) {
        XYSeries primSeries = new XYSeries("Prim");
        XYSeries kruskalSeries = new XYSeries("Kruskal");

        Map<Integer, java.util.List<Double>> primGroups = new TreeMap<>();
        Map<Integer, java.util.List<Double>> kruskalGroups = new TreeMap<>();

        for (MSTResult result : results) {
            int vertices = result.getVertexCount();
            double primTime = cleanTime(result.getPrimStats().elapsedMs());
            double kruskalTime = cleanTime(result.getKruskalStats().elapsedMs());

            int groupKey = (vertices / 50) * 50;

            primGroups.computeIfAbsent(groupKey, k -> new ArrayList<>()).add(primTime);
            kruskalGroups.computeIfAbsent(groupKey, k -> new ArrayList<>()).add(kruskalTime);
        }

        for (Map.Entry<Integer, java.util.List<Double>> entry : primGroups.entrySet()) {
            int vertices = entry.getKey();
            double avgPrimTime = entry.getValue().stream().mapToDouble(Double::doubleValue).average().orElse(0);
            double avgKruskalTime = kruskalGroups.get(vertices).stream().mapToDouble(Double::doubleValue).average().orElse(0);

            primSeries.add(vertices, avgPrimTime);
            kruskalSeries.add(vertices, avgKruskalTime);
        }

        addKeyPoints(results, primSeries, kruskalSeries);

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(primSeries);
        dataset.addSeries(kruskalSeries);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "MST Algorithms Execution Time Analysis",
                "Number of Vertices",
                "Execution Time (ms)",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        XYPlot plot = chart.getXYPlot();
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();

        renderer.setSeriesPaint(0, new Color(30, 144, 255));
        renderer.setSeriesPaint(1, new Color(50, 205, 50));
        renderer.setSeriesStroke(0, new BasicStroke(2.5f));
        renderer.setSeriesStroke(1, new BasicStroke(2.5f));
        renderer.setSeriesShapesVisible(0, false);
        renderer.setSeriesShapesVisible(1, false);

        plot.setRenderer(renderer);
        plot.setBackgroundPaint(Color.WHITE);

        saveChart(chart, filePath, 1000, 700);
    }

    private static void addKeyPoints(java.util.List<MSTResult> results, XYSeries primSeries, XYSeries kruskalSeries) {
        if (results.isEmpty()) return;

        MSTResult smallest = results.get(0);
        primSeries.add(smallest.getVertexCount(), cleanTime(smallest.getPrimStats().elapsedMs()));
        kruskalSeries.add(smallest.getVertexCount(), cleanTime(smallest.getKruskalStats().elapsedMs()));

        int quarter = results.size() / 4;
        int half = results.size() / 2;
        int threeQuarters = 3 * results.size() / 4;

        if (quarter < results.size()) {
            MSTResult q1 = results.get(quarter);
            primSeries.add(q1.getVertexCount(), cleanTime(q1.getPrimStats().elapsedMs()));
            kruskalSeries.add(q1.getVertexCount(), cleanTime(q1.getKruskalStats().elapsedMs()));
        }

        if (half < results.size()) {
            MSTResult median = results.get(half);
            primSeries.add(median.getVertexCount(), cleanTime(median.getPrimStats().elapsedMs()));
            kruskalSeries.add(median.getVertexCount(), cleanTime(median.getKruskalStats().elapsedMs()));
        }

        if (threeQuarters < results.size()) {
            MSTResult q3 = results.get(threeQuarters);
            primSeries.add(q3.getVertexCount(), cleanTime(q3.getPrimStats().elapsedMs()));
            kruskalSeries.add(q3.getVertexCount(), cleanTime(q3.getKruskalStats().elapsedMs()));
        }

        MSTResult largest = results.get(results.size() - 1);
        primSeries.add(largest.getVertexCount(), cleanTime(largest.getPrimStats().elapsedMs()));
        kruskalSeries.add(largest.getVertexCount(), cleanTime(largest.getKruskalStats().elapsedMs()));
    }

    private static void generatePerformanceByCategoryChart(java.util.List<MSTResult> results, String filePath) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        Map<String, java.util.List<Double>> primTimes = new HashMap<>();
        Map<String, java.util.List<Double>> kruskalTimes = new HashMap<>();

        for (MSTResult result : results) {
            String category = getGraphCategory(result.getVertexCount());
            double primTime = cleanTime(result.getPrimStats().elapsedMs());
            double kruskalTime = cleanTime(result.getKruskalStats().elapsedMs());

            primTimes.computeIfAbsent(category, k -> new ArrayList<>()).add(primTime);
            kruskalTimes.computeIfAbsent(category, k -> new ArrayList<>()).add(kruskalTime);
        }

        for (String category : Arrays.asList("Small", "Medium", "Large", "Extra Large")) {
            if (primTimes.containsKey(category)) {
                double avgPrim = primTimes.get(category).stream().mapToDouble(Double::doubleValue).average().orElse(0);
                double avgKruskal = kruskalTimes.get(category).stream().mapToDouble(Double::doubleValue).average().orElse(0);

                dataset.addValue(avgPrim, "Prim", category);
                dataset.addValue(avgKruskal, "Kruskal", category);
            }
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "MST Algorithms Performance by Graph Size Categories",
                "Graph Category",
                "Average Execution Time (ms)",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        saveChart(chart, filePath, 900, 600);
    }

    private static void generateOperationsChart(java.util.List<MSTResult> results, String filePath) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        java.util.List<MSTResult> largeGraphs = results.stream()
                .filter(r -> r.getVertexCount() > 500)
                .sorted((a, b) -> Integer.compare(b.getVertexCount(), a.getVertexCount()))
                .limit(6)
                .toList();

        for (MSTResult result : largeGraphs) {
            String label = "V=" + result.getVertexCount();
            dataset.addValue(result.getPrimStats().totalOps() / 1000.0, "Prim (K ops)", label);
            dataset.addValue(result.getKruskalStats().totalOps() / 1000.0, "Kruskal (K ops)", label);
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "MST Algorithms Operations Comparison",
                "Graph Size",
                "Operations (thousands)",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        saveChart(chart, filePath, 900, 600);
    }

    private static double cleanTime(double time) {
        if (Double.isNaN(time) || Double.isInfinite(time) || time < 0) {
            return 0.1;
        }
        return Math.max(0.1, time);
    }

    private static String getGraphCategory(int vertexCount) {
        if (vertexCount <= 50) return "Small";
        else if (vertexCount <= 300) return "Medium";
        else if (vertexCount <= 1000) return "Large";
        else return "Extra Large";
    }

    private static void saveChart(JFreeChart chart, String filePath, int width, int height) {
        try {
            ChartUtils.saveChartAsPNG(new File(filePath), chart, width, height);
            System.out.println("Created: " + filePath);
        } catch (Exception e) {
            System.err.println("Failed to create: " + filePath);
        }
    }
}