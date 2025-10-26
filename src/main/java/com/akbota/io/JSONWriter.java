package com.akbota.io;

import com.akbota.model.MSTResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.util.List;

public class JSONWriter {

    private static final ObjectMapper M = new ObjectMapper();

    public static void writeResults(File f, List<MSTResult> results) throws Exception {
        ObjectNode root = M.createObjectNode();
        ArrayNode arr = M.createArrayNode();

        for (MSTResult r : results) {
            ObjectNode rn = M.createObjectNode();
            rn.put("graph_id", r.getGraphId());

            ObjectNode inputStats = M.createObjectNode();
            inputStats.put("vertices", r.getVertexCount());
            inputStats.put("edges", r.getEdgeCount());
            rn.set("input_stats", inputStats);

            ObjectNode prim = M.createObjectNode();
            prim.set("mst_edges", M.valueToTree(r.getPrimMstEdges()));
            prim.put("total_cost", r.getPrimTotalCost());
            prim.put("operations_count", r.getPrimStats().totalOps());
            prim.put("execution_time_ms", r.getPrimStats().elapsedMs());
            rn.set("prim", prim);

            ObjectNode kr = M.createObjectNode();
            kr.set("mst_edges", M.valueToTree(r.getKruskalMstEdges()));
            kr.put("total_cost", r.getKruskalTotalCost());
            kr.put("operations_count", r.getKruskalStats().totalOps());
            kr.put("execution_time_ms", r.getKruskalStats().elapsedMs());
            rn.set("kruskal", kr);

            arr.add(rn);
        }

        root.set("results", arr);
        M.writerWithDefaultPrettyPrinter().writeValue(f, root);
    }
}
