package com.akbota.generator;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class DatasetGenerator {
    private static final ObjectMapper M = new ObjectMapper();

    public static void generate(String path, long seed) throws Exception {
        Random rnd = new Random(seed);
        ObjectNode root = M.createObjectNode();
        ArrayNode arr = M.createArrayNode();
        int id = 1;

        for (int i = 0; i < 8; i++) {
            arr.add(singleGraphNode(id++, 5 + rnd.nextInt(20), 0.3 + rnd.nextDouble() * 0.4, rnd));
        }

        for (int i = 0; i < 12; i++) {
            arr.add(singleGraphNode(id++, 50 + rnd.nextInt(200), 0.1 + rnd.nextDouble() * 0.2, rnd));
        }

        for (int i = 0; i < 8; i++) {
            arr.add(singleGraphNode(id++, 300 + rnd.nextInt(500), 0.05 + rnd.nextDouble() * 0.1, rnd));
        }

        int[] extraSizes = new int[]{1000, 1200, 1500, 1800, 2000};
        for (int size : extraSizes) {
            arr.add(singleGraphNode(id++, size, 0.01 + rnd.nextDouble() * 0.03, rnd));
        }

        root.set("graphs", arr);
        M.writerWithDefaultPrettyPrinter().writeValue(new File(path), root);
    }

    private static ObjectNode singleGraphNode(int id, int n, double density, Random r) {
        ObjectNode node = M.createObjectNode();
        node.put("id", id);

        ArrayNode nodes = M.createArrayNode();
        for (int i = 0; i < n; i++) nodes.add("V" + i);
        node.set("nodes", nodes);

        ArrayNode edges = M.createArrayNode();

        for (int i = 0; i < n - 1; i++) {
            ObjectNode e = M.createObjectNode();
            e.put("from", "V" + i);
            e.put("to", "V" + (i + 1));
            e.put("weight", 1 + r.nextInt(50 + n / 10));
            edges.add(e);
        }

        long maxEdges = (long) n * (n - 1) / 2;
        int targetEdges = (int) Math.min(maxEdges, (int) (density * maxEdges));
        Set<String> added = new HashSet<>();

        for (int i = 0; i < n - 1; i++) {
            added.add(edgeKey("V" + i, "V" + (i + 1)));
        }

        while (edges.size() < targetEdges) {
            int a = r.nextInt(n), b = r.nextInt(n);
            if (a == b) continue;
            String k = edgeKey("V" + a, "V" + b);
            if (added.contains(k)) continue;
            added.add(k);
            ObjectNode e = M.createObjectNode();
            e.put("from", "V" + a);
            e.put("to", "V" + b);
            e.put("weight", 1 + r.nextInt(100 + n / 5));
            edges.add(e);
        }

        node.set("edges", edges);
        return node;
    }

    private static String edgeKey(String a, String b) {
        return a.compareTo(b) < 0 ? a + "-" + b : b + "-" + a;
    }
}