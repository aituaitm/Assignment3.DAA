package com.akbota.graph;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;
import java.util.List;

public class GraphVisualizer {

    public static void saveGraphImage(Graph graph, String outPath, List<Edge> highlightEdges) {
        int W = 1200, H = 800;
        BufferedImage bi = new BufferedImage(W, H, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = bi.createGraphics();

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, W, H);

        int n = graph.nodes.size();
        Map<String, Point> coords = layout(graph, W, H);

        g.setStroke(new BasicStroke(1f));

        for (Edge e : graph.edges) {
            Point p1 = coords.get(e.from);
            Point p2 = coords.get(e.to);

            boolean isHighlight = containsEdge(highlightEdges, e);

            g.setColor(isHighlight ? Color.RED : Color.GRAY);
            g.drawLine(p1.x, p1.y, p2.x, p2.y);

            int mx = (p1.x + p2.x) / 2;
            int my = (p1.y + p2.y) / 2;

            g.setColor(Color.BLACK);
            g.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g.drawString(String.valueOf(e.weight), mx + 3, my - 3);
        }

        int r = Math.max(4, Math.min(12, 600 / Math.max(1, n)));
        for (String node : graph.nodes) {
            Point p = coords.get(node);

            g.setColor(Color.BLUE);
            g.fillOval(p.x - r, p.y - r, r * 2, r * 2);

            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.BOLD, Math.max(10, r)));
            g.drawString(node, p.x - r / 2, p.y + r / 2);
        }

        try {
            ImageIO.write(bi, "PNG", new File(outPath));
        } catch (Exception ex) {
            System.err.println("Error saving graph PNG: " + ex.getMessage());
        } finally {
            g.dispose();
        }
    }

    private static boolean containsEdge(List<Edge> highlightEdges, Edge e) {
        if (highlightEdges == null) return false;

        for (Edge he : highlightEdges) {
            if ((he.from.equals(e.from) && he.to.equals(e.to) && he.weight == e.weight) ||
                    (he.from.equals(e.to) && he.to.equals(e.from) && he.weight == e.weight)) {
                return true;
            }
        }
        return false;
    }

    private static Map<String, Point> layout(Graph graph, int W, int H) {
        Map<String, Point> map = new HashMap<>();
        int n = graph.nodes.size();

        if (n <= 200) {
            int cx = W / 2, cy = H / 2;
            int rad = Math.min(W, H) / 2 - 60;

            for (int i = 0; i < n; i++) {
                double ang = 2 * Math.PI * i / n;
                int x = cx + (int)(rad * Math.cos(ang));
                int y = cy + (int)(rad * Math.sin(ang));

                map.put(graph.nodes.get(i), new Point(x, y));
            }

        } else {
            int cols = (int) Math.ceil(Math.sqrt(n));
            int rows = (int) Math.ceil((double) n / cols);
            int margin = 60;

            int gw = (W - 2 * margin) / cols;
            int gh = (H - 2 * margin) / rows;

            int idx = 0;

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (idx >= n) break;

                    int x = margin + c * gw + gw / 2;
                    int y = margin + r * gh + gh / 2;

                    map.put(graph.nodes.get(idx), new Point(x, y));
                    idx++;
                }
            }
        }

        return map;
    }
}
