package com.example.mst.app;

import com.google.gson.*;
import java.io.FileWriter;
import java.nio.file.Path;
import java.util.*;


public class DatasetGenerator {

    private static final Random RND = new Random(42);

    public static void main(String[] args) throws Exception {
        Path outSmall = Path.of("data/input_small.json");
        Path outMedium = Path.of("data/input_medium.json");
        Path outLarge = Path.of("data/input_large.json");

        // Генерация 10 графов в каждом наборе
        writeDataset(outSmall, 10, 4, 6, 0.40);     // small
        writeDataset(outMedium, 10, 10, 15, 0.35);  // medium
        writeDataset(outLarge, 12, 20, 30, 0.25);   // large

        System.out.println("✅ Datasets generated in /data/");
    }

    // Создание набора графов
    static void writeDataset(Path path, int count, int minV, int maxV, double extraDensity) throws Exception {
        JsonObject root = new JsonObject();
        JsonArray graphs = new JsonArray();

        for (int i = 1; i <= count; i++) {
            int V = rand(minV, maxV);
            List<String> nodes = new ArrayList<>();
            for (int v = 0; v < V; v++) nodes.add(String.valueOf((char) ('A' + v)));

            // Создаём связный граф (минимум одно ребро между вершинами)
            List<int[]> edges = new ArrayList<>();
            List<Integer> order = new ArrayList<>();
            for (int v = 0; v < V; v++) order.add(v);
            Collections.shuffle(order, RND);
            for (int k = 1; k < V; k++) {
                int a = order.get(k);
                int b = order.get(RND.nextInt(k));
                edges.add(new int[]{a, b, rand(1, 10)});
            }

            // Добавляем дополнительные рёбра
            List<int[]> candidates = new ArrayList<>();
            for (int a = 0; a < V; a++)
                for (int b = a + 1; b < V; b++)
                    if (!containsEdge(edges, a, b))
                        candidates.add(new int[]{a, b, rand(1, 15)});

            int extra = (int) Math.round(candidates.size() * extraDensity);
            Collections.shuffle(candidates, RND);
            for (int k = 0; k < extra; k++) edges.add(candidates.get(k));

            // JSON-граф
            JsonObject g = new JsonObject();
            g.addProperty("id", i);

            JsonArray jnodes = new JsonArray();
            nodes.forEach(jnodes::add);
            g.add("nodes", jnodes);

            JsonArray jedges = new JsonArray();
            for (int[] e : edges) {
                JsonObject eo = new JsonObject();
                eo.addProperty("from", nodes.get(e[0]));
                eo.addProperty("to", nodes.get(e[1]));
                eo.addProperty("weight", e[2]);
                jedges.add(eo);
            }
            g.add("edges", jedges);

            graphs.add(g);
        }

        root.add("graphs", graphs);
        path.getParent().toFile().mkdirs();
        try (FileWriter w = new FileWriter(path.toFile())) {
            new GsonBuilder().setPrettyPrinting().create().toJson(root, w);
        }
    }

    static boolean containsEdge(List<int[]> edges, int a, int b) {
        for (int[] e : edges) {
            if ((e[0] == a && e[1] == b) || (e[0] == b && e[1] == a)) return true;
        }
        return false;
    }

    static int rand(int lo, int hi) { return lo + RND.nextInt(hi - lo + 1); }
}
