package com.example.mst.app;

import com.example.mst.algo.KruskalMST;
import com.example.mst.algo.PrimMST;
import com.example.mst.io.JsonIO;
import com.example.mst.model.Edge;
import com.example.mst.model.Graph;
import com.google.gson.*;

import java.nio.file.Path;
import java.util.List;

/**
 * Главный класс для запуска задания: читает input.json, считает MST (Prim + Kruskal)
 * и записывает результаты в output.json
 */
public class Runner {
    public static void main(String[] args) throws Exception {
        // если не переданы аргументы, выводим подсказку
        if (args.length < 2) {
            System.err.println("Usage: java -cp <jar> com.example.mst.app.Runner <input.json> <output.json>");
            System.exit(1);
        }

        Path in = Path.of(args[0]);
        Path out = Path.of(args[1]);

        // читаем все графы из входного JSON
        List<Graph> graphs = JsonIO.readGraphs(in);
        JsonArray results = new JsonArray();

        int id = 1;
        for (Graph g : graphs) {
            PrimMST prim = new PrimMST();
            KruskalMST kr = new KruskalMST();

            long t0 = System.nanoTime();
            PrimMST.Result pr = prim.compute(g);
            long t1 = System.nanoTime();
            double primMs = (t1 - t0) / 1_000_000.0;

            long t2 = System.nanoTime();
            KruskalMST.Result krRes = kr.compute(g);
            long t3 = System.nanoTime();
            double krMs = (t3 - t2) / 1_000_000.0;

            if (Math.abs(pr.totalCost - krRes.totalCost) > 1e-9) {
                throw new IllegalStateException("Prim and Kruskal total cost mismatch on graph #" + id);
            }

            JsonObject row = new JsonObject();
            row.addProperty("graph_id", id++);
            JsonObject stats = new JsonObject();
            stats.addProperty("vertices", g.V());
            stats.addProperty("edges", g.E());
            row.add("input_stats", stats);

            row.add("prim", packAlgo(pr.mstEdges, pr.totalCost, pr.operations, primMs));
            row.add("kruskal", packAlgo(krRes.mstEdges, krRes.totalCost, krRes.operations, krMs));

            results.add(row);
        }

        // записываем в выходной JSON
        JsonIO.writeResults(out, results);
        System.out.println("✅ Results saved to: " + out.toAbsolutePath());
    }

    private static JsonObject packAlgo(List<Edge> edges, double cost, long ops, double ms) {
        JsonObject a = new JsonObject();
        JsonArray arr = new JsonArray();
        for (Edge e : edges) {
            JsonObject eo = new JsonObject();
            eo.addProperty("from", e.from);
            eo.addProperty("to", e.to);
            eo.addProperty("weight", e.weight);
            arr.add(eo);
        }
        a.add("mst_edges", arr);
        a.addProperty("total_cost", cost);
        a.addProperty("operations_count", ops);
        a.addProperty("execution_time_ms", ms);
        return a;
    }
}
