package com.example.mst.algo;

import com.example.mst.model.Edge;
import com.example.mst.model.Graph;

import java.util.*;

/**
 * Алгоритм Прима для поиска минимального остовного дерева (MST).
 * Использует приоритетную очередь и подсчитывает операции.
 */
public class PrimMST {

    public static class Result {
        public final List<Edge> mstEdges;
        public final double totalCost;
        public final long comparisons;
        public final long operations;

        public Result(List<Edge> mstEdges, double totalCost, long comparisons, long operations) {
            this.mstEdges = mstEdges;
            this.totalCost = totalCost;
            this.comparisons = comparisons;
            this.operations = operations;
        }
    }

    public Result compute(Graph g) {
        if (g.V() == 0) return new Result(List.of(), 0, 0, 0);

        Iterator<String> it = g.getNodes().iterator();
        String start = it.next(); // начальная вершина

        Set<String> inMST = new HashSet<>();
        inMST.add(start);

        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingDouble(e -> e.weight));
        long pushes = 0, pops = 0, comparisons = 0;

        // добавляем рёбра стартовой вершины
        for (Edge e : g.adj(start)) {
            pq.add(e);
            pushes++;
        }

        List<Edge> mst = new ArrayList<>();
        double totalCost = 0.0;

        while (!pq.isEmpty() && mst.size() < g.V() - 1) {
            Edge e = pq.poll();
            pops++;

            String u = e.from;
            String v = e.to;

            boolean uIn = inMST.contains(u);
            boolean vIn = inMST.contains(v);
            comparisons++;

            if (uIn && vIn) continue; // пропускаем цикл

            String newVertex = uIn ? v : u;
            inMST.add(newVertex);
            mst.add(e);
            totalCost += e.weight;

            for (Edge next : g.adj(newVertex)) {
                pq.add(next);
                pushes++;
            }
        }

        if (mst.size() != g.V() - 1)
            throw new IllegalStateException("Graph is disconnected: no MST");

        long operations = pushes + pops + comparisons;
        return new Result(mst, totalCost, comparisons, operations);
    }
}
