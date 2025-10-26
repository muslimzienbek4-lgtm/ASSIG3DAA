package com.example.mst.io;

import com.google.gson.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CsvExporter {

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage: java CsvExporter <input.json> <output.csv>");
            return;
        }

        Path input = Paths.get(args[0]);
        Path output = Paths.get(args[1]);

        String json = Files.readString(input);
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        JsonArray results = root.getAsJsonArray("results");

        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(output))) {
            pw.println("graph_id,vertices,edges,prim_cost,kruskal_cost,prim_time,kruskal_time,prim_ops,kruskal_ops");

            for (JsonElement e : results) {
                JsonObject obj = e.getAsJsonObject();
                int id = obj.get("graph_id").getAsInt();
                JsonObject stats = obj.getAsJsonObject("input_stats");
                JsonObject prim = obj.getAsJsonObject("prim");
                JsonObject kruskal = obj.getAsJsonObject("kruskal");

                pw.printf(
                        Locale.US,
                        "%d,%d,%d,%.2f,%.2f,%.3f,%.3f,%d,%d%n",
                        id,
                        stats.get("vertices").getAsInt(),
                        stats.get("edges").getAsInt(),
                        prim.get("total_cost").getAsDouble(),
                        kruskal.get("total_cost").getAsDouble(),
                        prim.get("execution_time_ms").getAsDouble(),
                        kruskal.get("execution_time_ms").getAsDouble(),
                        prim.get("operations_count").getAsLong(),
                        kruskal.get("operations_count").getAsLong()
                );
            }
        }

        System.out.println("✅ CSV exported to: " + output.toAbsolutePath());
    }
}
