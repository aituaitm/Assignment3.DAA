package com.akbota.io;

import com.akbota.graph.Edge;
import com.akbota.graph.Graph;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class JSONReader {

    private static final ObjectMapper M = new ObjectMapper();

    public static List<Graph> readGraphs(File f) throws Exception {
        JsonNode root = M.readTree(f);
        ArrayNode graphs = (ArrayNode) root.get("graphs");
        List<Graph> list = new ArrayList<>();

        for (JsonNode g : graphs) {
            ArrayNode nodes = (ArrayNode) g.get("nodes");
            List<String> nodeList = new ArrayList<>();
            for (JsonNode n : nodes) nodeList.add(n.asText());

            ArrayNode edges = (ArrayNode) g.get("edges");
            List<Edge> edgeList = new ArrayList<>();
            for (JsonNode e : edges) {
                String from = e.get("from").asText();
                String to = e.get("to").asText();
                int w = e.get("weight").asInt();
                edgeList.add(new Edge(from, to, w));
            }

            list.add(new Graph(nodeList, edgeList));
        }

        return list;
    }
}
