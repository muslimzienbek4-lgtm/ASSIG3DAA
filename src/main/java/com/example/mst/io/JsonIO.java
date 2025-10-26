package com.example.mst.io;

import com.example.mst.model.Edge;
import com.example.mst.model.Graph;
import com.google.gson.*;

import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Path;
import java.util.*;

/**
 * Класс для чтения и записи JSON файлов с графами и результатами MST.
 */
public class JsonIO {

    /** Чтение входных данных (graphs) из JSON */
    public static List<Graph> readGraphs(Path path) throws Exception {
        try (FileReader reader = new FileReader(path.toFile())) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            JsonArray arr = root.getAsJsonArray("graphs");
            List<Graph> graphs = new ArrayList<>();

            for (JsonElement ge : arr) {
                JsonObject gobj = ge.getAsJsonObject();
                Graph g = new Graph();

                for (JsonElement v : gobj.getAsJsonArray("nodes")) {
                    g.addNode(v.getAsString());
                }

                for (JsonElement e : gobj.getAsJsonArray("edges")) {
                    JsonObject eo = e.getAsJsonObject();
                    String from = eo.get("from").getAsString();
                    String to = eo.get("to").getAsString();
                    double weight = eo.get("weight").getAsDouble();
                    g.addEdge(from, to, weight);
                }

                graphs.add(g);
            }
            return graphs;
        }
    }

    /** Запись результатов Prim и Kruskal в JSON */
    public static void writeResults(Path path, JsonArray results) throws Exception {
        JsonObject root = new JsonObject();
        root.add("results", results);

        try (FileWriter writer = new FileWriter(path.toFile())) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(root, writer);
        }
    }
}
